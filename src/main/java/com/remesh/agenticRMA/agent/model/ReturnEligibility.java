package com.remesh.agenticRMA.agent.model;

import java.io.Serializable;

public record ReturnEligibility(
    boolean isEligible,
    String reason,
    boolean requiresManagerApproval
) implements Serializable {}