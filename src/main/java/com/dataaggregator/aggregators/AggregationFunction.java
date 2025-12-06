package com.dataaggregator.aggregators;

import java.util.List;
import java.util.Map;

/**
 * Interface for aggregation functions.
 * 
 * Standard pattern: All aggregation functions follow this interface.
 * Functions receive a list of records and a field name, return aggregated value.
 * 
 * Supported functions (all follow this pattern):
 * - SumAggregator: Sums numeric values
 * - CountAggregator: Counts records (field parameter ignored)
 * - AverageAggregator: Averages numeric values
 * - MinAggregator: Finds minimum value
 * - MaxAggregator: Finds maximum value
 */
public interface AggregationFunction {
    /**
     * Aggregate values from a list of records.
     * 
     * @param records List of records in the group
     * @param fieldName Field name to aggregate (ignored for count)
     * @return Aggregated value (Number for numeric aggregations, Integer for count)
     */
    Object aggregate(List<Map<String, Object>> records, String fieldName);
    
    /**
     * Get the function name (e.g., "sum", "count", "avg").
     */
    String getName();
}

