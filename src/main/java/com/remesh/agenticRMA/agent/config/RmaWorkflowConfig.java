package com.remesh.agenticRMA.agent.config;

import com.remesh.agenticRMA.agent.model.OrderDetails;
import com.remesh.agenticRMA.agent.model.ReturnEligibility;
import com.remesh.agenticRMA.agent.state.RmaState;
import org.bsc.langgraph4j.CompiledGraph;
import org.bsc.langgraph4j.StateGraph;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

import static org.bsc.langgraph4j.action.AsyncEdgeAction.edge_async;
import static org.bsc.langgraph4j.action.AsyncNodeAction.node_async;
import static org.bsc.langgraph4j.StateGraph.END;
import static org.bsc.langgraph4j.StateGraph.START;

@Configuration
public class RmaWorkflowConfig {

    @Bean
    public CompiledGraph<RmaState> rmaGraph() throws Exception {
        var workflow = new StateGraph<>(RmaState::new);

        // 1. Entry Node: Validate Customer & Order
        workflow.addNode("validate_order", node_async(state -> {
            System.out.println("--- Validating Order for User: " + state.userId() + " ---");
            // TODO: Replace with actual DB call
            var mockOrder = new OrderDetails("ORD-123", state.userId(), 150.00, List.of("Gaming Mouse"));
            
            return new RmaState(state.userId(), state.query(), state.messages(), mockOrder, state.eligibility(), state.finalResponse()).data();
        }));

        // 2. Policy Node: Check Eligibility (RAG placeholder)
        workflow.addNode("check_policy", node_async(state -> {
            System.out.println("--- Checking Return Policy ---");
            // TODO: Replace with Spring AI Vector Store lookup
            boolean isHighValue = state.order().totalAmount() > 100.00;
            var eligibility = new ReturnEligibility(true, "Standard 30-day return", isHighValue);
            
            return new RmaState(state.userId(), state.query(), state.messages(), state.order(), eligibility, state.finalResponse()).data();
        }));

        // 3. Action Node: Generate Label
        workflow.addNode("generate_label", node_async(state -> {
            System.out.println("--- Generating Shipping Label ---");
            // TODO: Call Shipping API
            return new RmaState(state.userId(), state.query(), state.messages(), state.order(), state.eligibility(), "APPROVED: Label generated (TRACK-999)").data();
        }));

        // 4. Human-in-the-Loop Node
        workflow.addNode("human_approval", node_async(state -> {
            System.out.println("--- Waiting for Manager Approval ---");
            // This node acts as a pause point. In a real app, you would use checkpointers to suspend here.
            return state.data(); 
        }));

        // Define Edges
        workflow.addEdge(START, "validate_order");
        workflow.addEdge("validate_order", "check_policy");

        // Conditional Logic
        workflow.addConditionalEdges("check_policy",
            edge_async(state -> {
                if (!state.eligibility().isEligible()) {
                    return "end";
                }
                if (state.eligibility().requiresManagerApproval()) {
                    return "human_approval";
                }
                return "generate_label";
            }),
            Map.of(
                "human_approval", "human_approval",
                "generate_label", "generate_label",
                "end", END
            )
        );

        workflow.addEdge("human_approval", "generate_label"); // Assuming manager approves
        workflow.addEdge("generate_label", END);

        return workflow.compile();
    }
}