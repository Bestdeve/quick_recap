package com.genai.agents.features.chart.service;
import com.genai.agents.features.chart.model.ChartData;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {

    private final ChatClient chatClient;
    private final MarketDataTool marketTool; // Store the bean reference

    public SummaryService(ChatClient.Builder builder, MarketDataTool marketTool) {
        this.marketTool = marketTool;
        this.chatClient = builder
                .defaultTools(marketTool) // This matches the method name
                //.defaultTools("getCricketDetails")
                .build();
    }

    public String createSummary(ChartData data, String externalContext) {
        return chatClient.prompt()
                .user(u -> u.text("""
                    You are a professional analyst. 
                    Using this chart data: %s 
                    MANDATORY STEP: You MUST call the 'getMarketTrend' tool to get the 2026 market context for this subject before writing.
                    Write a 4-5 line summary. Do not use Markdown or bolding.
                    Focus on the most important trend.
                    """.formatted(data.toString())))
                       // .tools(marketTool)
                .call()
                .content();
    }
}