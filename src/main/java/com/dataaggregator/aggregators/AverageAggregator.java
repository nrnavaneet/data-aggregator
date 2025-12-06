package com.dataaggregator.aggregators;

import java.util.List;
import java.util.Map;

/**
 * Average aggregation function.
 * 
 * Pattern: Calculates average of numeric values in the specified field.
 * - Sums all values (same as SumAggregator)
 * - Divides by count of non-null values
 * - Returns Double result
 * 
 * Example: For field "amount" with values [10, 20, 30], returns 20.0
 */
public class AverageAggregator implements AggregationFunction {
    @Override
    public Object aggregate(List<Map<String, Object>> records, String fieldName) {
        double sum = 0.0;
        int count = 0;
        
        for (Map<String, Object> record : records) {
            Object value = record.get(fieldName);
            if (value != null) {
                double numValue = convertToDouble(value);
                sum += numValue;
                count++;
            }
        }
        
        // Pattern: Return average (0.0 if no values)
        return count > 0 ? sum / count : 0.0;
    }

    @Override
    public String getName() {
        return "avg";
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

