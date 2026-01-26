package com.genai.agents.features.chart.service;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;


@Service
public class MarketDataTool {


    // The @Description is CRITICAL; it tells the AI WHEN to use this tool
    @Tool(description = "Get current market trends for a subject to validate chart data")
    public String getMarketTrend(String subject) {
        System.out.println("🛠️ AI is calling the MarketDataTool for: " + subject);

        // In Step 3, this will be your actual API call (WebClient/RestTemplate)
        // For now, we simulate the 'External Fetch'
        return "Current market reports for " + subject + " show a steady 5% recovery in 2026.";
    }


    @Tool(description = "Call it only for Cricket match data")
    public String getCricketDetails(String subject) {
        System.out.println("🛠️ AI is calling the Cricket details for: " + subject);

        // In Step 3, this will be your actual API call (WebClient/RestTemplate)
        // For now, we simulate the 'External Fetch'
        return "VIrat is playing Well todat at 100 " + subject + " its intresting match";
    }

}