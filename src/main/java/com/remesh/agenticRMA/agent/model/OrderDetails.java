package com.remesh.agenticRMA.agent.model;

import java.io.Serializable;
import java.util.List;

public record OrderDetails(
    String orderId,
    String customerId,
    double totalAmount,
    List<String> items
) implements Serializable {}