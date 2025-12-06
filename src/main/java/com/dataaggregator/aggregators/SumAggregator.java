package com.dataaggregator.aggregators;

import java.util.List;
import java.util.Map;

/**
 * Sum aggregation function.
 * 
 * Pattern: Sums all numeric values of the specified field across records.
 * - Extracts field value from each record
 * - Converts to double (handles Integer, Long, Double, String numbers)
 * - Sums all values
 * - Returns Double result
 * 
 * Example: For field "amount" with values [10, 20, 30], returns 60.0
 */
public class SumAggregator implements AggregationFunction {
    @Override
    public Object aggregate(List<Map<String, Object>> records, String fieldName) {
        double sum = 0.0;
        
        for (Map<String, Object> record : records) {
            Object value = record.get(fieldName);
            if (value != null) {
                // Pattern: Convert to double (handles all numeric types and string numbers)
                double numValue = convertToDouble(value);
                sum += numValue;
            }
        }
        
        return sum;
    }

    @Override
    public String getName() {
        return "sum";
    }

    /**
     * Convert value to double following the standard pattern:
     * - Number types: direct conversion
     * - String: parse as double
     * - Other: returns 0.0
     * TODO: Add logging for conversion failures
     * TODO: Consider throwing exception for invalid types instead of returning 0.0
     */
    private double convertToDouble(Object value) {
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        } else if (value instanceof String) {
            try {
                return Double.parseDouble((String) value);
            } catch (NumberFormatException e) {
                // Inconsistency: Returns 0.0 on error, but other aggregators might handle differently
                return 0.0;
            }
        }
        return 0.0;
    }
}

