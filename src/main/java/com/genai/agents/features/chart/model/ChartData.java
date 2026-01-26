package com.genai.agents.features.chart.model;

import java.util.List;

public record ChartData(
        String chartType,
        String subject,
        String xAxisLabel,
        String yAxisLabel,
        List<DataPoint> points
) {}

record DataPoint(String label, Double value) {}