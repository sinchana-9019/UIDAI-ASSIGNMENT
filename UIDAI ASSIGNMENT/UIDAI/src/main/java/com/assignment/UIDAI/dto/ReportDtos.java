package com.assignment.UIDAI.dto;

public class ReportDtos {
    public record SessionReport(
            int totalCaptures,
            double averageBlurScore,
            int brightCaptures,
            int darkCaptures,
            int perfectCaptures,
            int livenessPassRate
    ) {}
}


