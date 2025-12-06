package com.dataaggregator.core;

import java.util.HashMap;
import java.util.Map;

/**
 * Result of aggregating a group of records.
 * 
 * Pattern: Each result contains:
 * - Group keys: The values of the fields specified in groupBy
 * - Aggregated values: Results of aggregation functions
 * 
 * Example structure:
 * {
 *   "region": "US",
 *   "product": "Widget",
 *   "total_sales": 1500.0,
 *   "transaction_count": 10,
 *   "average_amount": 150.0
 * }
 */
public class AggregationResult {
    private final Map<String, Object> groupKeys;
    private final Map<String, Object> aggregatedValues;

    public AggregationResult(Map<String, Object> groupKeys, Map<String, Object> aggregatedValues) {
        this.groupKeys = new HashMap<>(groupKeys);
        this.aggregatedValues = new HashMap<>(aggregatedValues);
    }

    public Map<String, Object> getGroupKeys() {
        return new HashMap<>(groupKeys);
    }

    public Map<String, Object> getAggregatedValues() {
        return new HashMap<>(aggregatedValues);
    }

    /**
     * Convert to a flat map suitable for JSON output.
     * Pattern: Merge group keys and aggregated values into single map.
     */
    public Map<String, Object> toMap() {
        Map<String, Object> result = new HashMap<>(groupKeys);
        result.putAll(aggregatedValues);
        return result;
    }
}

