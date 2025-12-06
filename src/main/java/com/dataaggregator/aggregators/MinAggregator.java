package com.dataaggregator.aggregators;

import java.util.List;
import java.util.Map;

/**
 * Minimum aggregation function.
 * 
 * Pattern: Finds the minimum numeric value in the specified field.
 * - Iterates through records
 * - Converts field values to double
 * - Tracks minimum value
 * - Returns Double result (or null if no values)
 * 
 * Example: For field "amount" with values [10, 20, 30], returns 10.0
 */
public class MinAggregator implements AggregationFunction {
    @Override
    public Object aggregate(List<Map<String, Object>> records, String fieldName) {
        Double min = null;
        
        for (Map<String, Object> record : records) {
            Object value = record.get(fieldName);
            if (value != null) {
                double numValue = convertToDouble(value);
                if (min == null || numValue < min) {
                    min = numValue;
                }
            }
        }
        
        // Pattern: Return minimum or 0.0 if no values found
        return min != null ? min : 0.0;
    }

    @Override
    public String getName() {
        return "min";
    }

    private double convertToDouble(Object value) {
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        } else if (value instanceof String) {
            try {
                return Double.parseDouble((String) value);
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }
        return 0.0;
    }
}

