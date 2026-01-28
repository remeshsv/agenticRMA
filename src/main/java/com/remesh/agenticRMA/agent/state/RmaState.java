package com.remesh.agenticRMA.agent.state;

import com.remesh.agenticRMA.agent.model.OrderDetails;
import com.remesh.agenticRMA.agent.model.ReturnEligibility;
import org.bsc.langgraph4j.state.AgentState;
import org.springframework.ai.chat.messages.Message;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RmaState extends AgentState {

    public RmaState(Map<String, Object> initData) {
        super(initData);
    }

    public RmaState(String userId, String query, List<Message> messages, OrderDetails order, ReturnEligibility eligibility, String finalResponse) {
        super(createMap(userId, query, messages, order, eligibility, finalResponse));
    }

    private static Map<String, Object> createMap(String userId, String query, List<Message> messages, OrderDetails order, ReturnEligibility eligibility, String finalResponse) {
        Map<String, Object> map = new HashMap<>();
        if (userId != null) map.put("userId", userId);
        if (query != null) map.put("query", query);
        if (messages != null) map.put("messages", messages);
        if (order != null) map.put("order", order);
        if (eligibility != null) map.put("eligibility", eligibility);
        if (finalResponse != null) map.put("finalResponse", finalResponse);
        return map;
    }

    public String userId() {
        return this.<String>value("userId").orElse(null);
    }

    public String query() {
        return this.<String>value("query").orElse(null);
    }

    public List<Message> messages() {
        return this.<List<Message>>value("messages").orElse(Collections.emptyList());
    }

    public OrderDetails order() {
        return this.<OrderDetails>value("order").orElse(null);
    }

    public ReturnEligibility eligibility() {
        return this.<ReturnEligibility>value("eligibility").orElse(null);
    }

    public String finalResponse() {
        return this.<String>value("finalResponse").orElse(null);
    }
}
