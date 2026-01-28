package com.remesh.agenticRMA.agent.runner;

import com.remesh.agenticRMA.agent.state.RmaState;
import org.bsc.langgraph4j.CompiledGraph;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RmaRunner implements CommandLineRunner {

    private final CompiledGraph<RmaState> rmaGraph;

    public RmaRunner(CompiledGraph<RmaState> rmaGraph) {
        this.rmaGraph = rmaGraph;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("==========================================");
        System.out.println("🚀 Starting RMA Agent Workflow");
        System.out.println("==========================================");

        // Initialize state with a user and a query
        var initialState = new RmaState("USER-007", "I want to return my gaming mouse", List.of(), null, null, null);

        // Execute the graph
        var result = rmaGraph.invoke(initialState.data()).get();

        System.out.println("==========================================");
        System.out.println("🏁 Workflow Finished");
        System.out.println("Final Response: " + result.finalResponse());
        System.out.println("==========================================");
    }
}