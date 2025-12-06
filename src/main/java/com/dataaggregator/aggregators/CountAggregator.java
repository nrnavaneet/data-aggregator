package com.dataaggregator.aggregators;

import java.util.List;
import java.util.Map;

/**
 * Count aggregation function.
 * 
 * Pattern: Counts the number of records in the group.
 * - fieldName parameter is ignored (counts all records)
 * - Returns Integer result
 * 
 * Example: For 5 records, returns 5
 */
public class CountAggregator implements AggregationFunction {
    @Override
    public Object aggregate(List<Map<String, Object>> records, String fieldName) {
        // Pattern: Simply return the count of records (fieldName ignored)
        return records.size();
    }

    @Override
    public String getName() {
        return "count";
    }
}

