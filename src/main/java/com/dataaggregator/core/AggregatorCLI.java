package com.dataaggregator.core;

import com.dataaggregator.config.AggregationConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * Command-line interface for data aggregation.
 * 
 * Usage pattern:
 * AggregatorCLI --config <config.yaml> --input <data.json>
 * 
 * Pattern:
 * 1. Load configuration from YAML file
 * 2. Load input data from JSON file (array of records)
 * 3. Create AggregationEngine with config
 * 4. Run aggregation
 * 5. Output results as JSON
 */
public class AggregatorCLI {
    public static void main(String[] args) {
        if (args.length < 4) {
            System.out.println("Usage: AggregatorCLI --config <config.yaml> --input <data.json>");
            System.exit(1);
        }

        String configPath = null;
        String inputPath = null;

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--config") && i + 1 < args.length) {
                configPath = args[i + 1];
            } else if (args[i].equals("--input") && i + 1 < args.length) {
                inputPath = args[i + 1];
            }
        }

        if (configPath == null || inputPath == null) {
            System.err.println("Error: --config and --input are required");
            System.exit(1);
        }

        try {
            // Pattern: Load config and data following standard pattern
            AggregationConfig config = loadConfig(configPath);
            List<Map<String, Object>> records = loadData(inputPath);
            
            // Pattern: Create engine and aggregate
            AggregationEngine engine = new AggregationEngine(config);
            List<AggregationResult> results = engine.aggregate(records);
            
            // Pattern: Output results as JSON
            outputResults(results);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Load configuration from YAML file.
     * Pattern: Use Jackson YAML mapper to deserialize config.
     * TODO: Add validation for required config fields (name, groupBy, aggregations)
     * TODO: Handle malformed YAML with better error messages
     */
    private static AggregationConfig loadConfig(String path) throws IOException {
        // TODO: Add file existence check before reading
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        return mapper.readValue(new File(path), AggregationConfig.class);
    }

    /**
     * Load data from JSON file.
     * Pattern: Expect JSON array of objects, convert to List<Map<String, Object>>.
     * TODO: Add support for JSONL format (one JSON object per line)
     * TODO: Handle large files with streaming parser
     */
    @SuppressWarnings("unchecked")
    private static List<Map<String, Object>> loadData(String path) throws IOException {
        // TODO: Add file existence and readability checks
        ObjectMapper mapper = new ObjectMapper();
        Object data = mapper.readValue(new File(path), Object.class);
        
        if (data instanceof List) {
            return (List<Map<String, Object>>) data;
        } else {
            throw new IOException("Input data must be a JSON array");
        }
    }

    /**
     * Output results as JSON.
     * Pattern: Convert each AggregationResult to map, serialize as JSON array.
     */
    private static void outputResults(List<AggregationResult> results) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Map<String, Object>> output = new ArrayList<>();
        
        for (AggregationResult result : results) {
            output.add(result.toMap());
        }
        
        String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(output);
        System.out.println(json);
    }
}

