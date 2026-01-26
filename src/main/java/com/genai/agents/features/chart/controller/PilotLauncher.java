package com.genai.agents.features.chart.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.genai.agents.features.chart.service.ChartExtractionService;
import com.genai.agents.features.chart.service.SummaryService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import com.genai.agents.features.chart.model.ChartData;

import org.springframework.core.io.Resource;
import org.springframework.core.io.FileSystemResource; // Useful for loading files from a path


import java.nio.file.Files;
import java.nio.file.Paths;

@Component
public class PilotLauncher implements CommandLineRunner {

    private final ChartExtractionService extractionService;
    private final SummaryService summaryService;

    @Value("${app.folder.input}")
    private String inputPath;

    @Value("${app.folder.output}")
    private String outputPath;

    public PilotLauncher(ChartExtractionService extractionService, SummaryService summaryService) {
        this.extractionService = extractionService;
        this.summaryService = summaryService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 Starting 100-Image Pilot Pipeline...");

        File folder = new File(inputPath);
        File[] images = folder.listFiles((dir, name) -> name.toLowerCase().matches(".*\\.(png|jpg|jpeg)"));

        if (images == null || images.length == 0) {
            System.err.println("❌ No images found in " + inputPath);
            return;
        }

        int limit = Math.min(images.length, 5);
        for (int i = 0; i < limit; i++) {
            processImage(images[i]);
        }

        System.out.println("✅ Pilot completed. Results available in " + outputPath);
    }

    private void processImage(File imageFile) {
        try {
            Resource resource = new FileSystemResource(imageFile);

            // STEP 1 & 2: Extract structured data
            ChartData data = extractionService.extractChartDetails(resource);

            ObjectMapper mapper = new ObjectMapper();
            // Enable "Pretty Printing" to make it readable
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            // Convert object to JSON string and print
            String json = mapper.writeValueAsString(data);
            System.out.println("****************************"+json);

            // STEP 3: (Optional) External Fetch - currently passed to summary
            String externalInfo = "Fetched market trend data for " + data.subject();

            // STEP 4: Generate 4-5 line summary
            String summary = summaryService.createSummary(data, externalInfo);

            // SAVE TO FOLDER 2
            String fileName = imageFile.getName().replaceFirst("[.][^.]+$", "") + ".txt";
            Files.writeString(Paths.get(outputPath, fileName), summary);

        } catch (Exception e) {
            System.err.println("Error processing " + imageFile.getName() + ": " + e.getMessage());
        }
    }
}
