package com.dataaggregator.core;

import com.dataaggregator.aggregators.*;
import com.dataaggregator.config.AggregationConfig;
import java.util.*;

/**
 * Main aggregation engine that groups records and applies aggregation functions.
 * 
 * Standard Pattern:
 * 1. Group records by specified fields (groupBy)
 * 2. For each group, apply all aggregation functions
 * 3. Return list of AggregationResult objects
 * 
 * Example usage:
 * - groupBy: ["region", "product"]
 * - aggregations: sum(amount), count(), avg(amount)
 * - Result: One AggregationResult per unique (region, product) combination
 */
public class AggregationEngine {
    private final AggregationConfig config;
    private final Map<String, AggregationFunction> functions;

    public AggregationEngine(AggregationConfig config) {
        this.config = config;
        this.functions = initializeFunctions();
    }

    /**
     * Aggregate records following the standard pattern.
     * 
     * Pattern:
     * 1. Group records by groupBy fields
     * 2. For each group, extract group key values
     * 3. Apply each aggregation function to the group
     * 4. Create AggregationResult with group keys and aggregated values
     */
    public List<AggregationResult> aggregate(List<Map<String, Object>> records) {
        // Step 1: Group records by groupBy fields
        Map<String, List<Map<String, Object>>> groups = groupRecords(records);
        
        // Step 2: Apply aggregations to each group
        List<AggregationResult> results = new ArrayList<>();
        for (Map.Entry<String, List<Map<String, Object>>> entry : groups.entrySet()) {
            Map<String, Object> groupKeys = parseGroupKey(entry.getKey());
            List<Map<String, Object>> groupRecords = entry.getValue();
            
            // Step 3: Apply all aggregation functions
            Map<String, Object> aggregatedValues = new HashMap<>();
            for (AggregationConfig.AggregationFunctionSpec aggSpec : config.getAggregations()) {
                AggregationFunction function = functions.get(aggSpec.getFunction());
                if (function != null) {
                    // TODO: Handle null field for count function more explicitly
                    // TODO: Add validation that field exists in records for non-count functions
                    Object value = function.aggregate(groupRecords, aggSpec.getField());
                    aggregatedValues.put(aggSpec.getName(), value);
                } else {
                    // TODO: Log warning for unknown function instead of silently skipping
                }
            }
            
            // Step 4: Create result
            results.add(new AggregationResult(groupKeys, aggregatedValues));
        }
        
        return results;
    }

    /**
     * Group records by the fields specified in groupBy.
     * Pattern: Create a composite key from groupBy field values.
     * TODO: Handle null values in groupBy fields (currently converts to "null" string)
     * TODO: Add case-insensitive grouping option
     */
    private Map<String, List<Map<String, Object>>> groupRecords(List<Map<String, Object>> records) {
        Map<String, List<Map<String, Object>>> groups = new HashMap<>();
        
        for (Map<String, Object> record : records) {
            // Pattern: Create composite key from groupBy field values
            // Note: Null handling - converts null to "null" string, may need refinement
            StringBuilder keyBuilder = new StringBuilder();
            for (String field : config.getGroupBy()) {
                Object value = record.get(field);
                // Inconsistency: Some aggregators handle null differently - this uses "null" string
                keyBuilder.append(value != null ? value.toString() : "null");
                keyBuilder.append("|"); // Separator - TODO: Use configurable separator
            }
            String key = keyBuilder.toString();
            
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(record);
        }
        
        return groups;
    }

    /**
     * Parse group key back into field values.
     * Pattern: Reverse the key creation process.
     */
    private Map<String, Object> parseGroupKey(String key) {
        Map<String, Object> groupKeys = new HashMap<>();
        String[] values = key.split("\\|");
        List<String> groupByFields = config.getGroupBy();
        
        for (int i = 0; i < groupByFields.size() && i < values.length; i++) {
            groupKeys.put(groupByFields.get(i), values[i]);
        }
        
        return groupKeys;
    }

    /**
     * Initialize aggregation functions following the standard pattern.
     * Pattern: Map function names to function implementations.
     */
    private Map<String, AggregationFunction> initializeFunctions() {
        Map<String, AggregationFunction> funcs = new HashMap<>();
        funcs.put("sum", new SumAggregator());
        funcs.put("count", new CountAggregator());
        funcs.put("avg", new AverageAggregator());
        funcs.put("min", new MinAggregator());
        funcs.put("max", new MaxAggregator());
        return funcs;
    }
}

