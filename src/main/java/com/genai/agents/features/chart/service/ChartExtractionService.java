package com.genai.agents.features.chart.service;

import com.genai.agents.features.chart.model.ChartData;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
// Spring Framework Core (for the 'Resource' type)
import org.springframework.core.io.Resource;
import org.springframework.core.io.FileSystemResource; // Useful for loading files from a path

// Spring AI (for the AI client and multimodality)
import org.springframework.ai.chat.client.ChatClient;

// Spring Utility (for MimeTypeUtils)
import org.springframework.util.MimeTypeUtils;

// Standard Java imports for the project structure
import java.util.List;
import java.nio.file.Path;

@Service
public class ChartExtractionService {

    private final ChatClient chatClient;

    // Inject the ChatClient bean directly
    public ChartExtractionService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChartData extractChartDetails(Resource imageResource) {
        return chatClient.prompt()
                .user(u -> u
                        .text("Extract the chart type, labels, and all numeric data points from this image.")
                        .media(MimeTypeUtils.IMAGE_PNG, imageResource) // Tells Gemini it's a PNG
                )
                .call()
                .entity(ChartData.class); // Automatically maps JSON response to your Java Record
    }
}