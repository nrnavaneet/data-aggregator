package com.dataaggregator.aggregators;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests demonstrating the sum aggregation pattern.
 */
class SumAggregatorTest {
    @Test
    void testSumAggregation() {
        SumAggregator aggregator = new SumAggregator();
        
        List<Map<String, Object>> records = new ArrayList<>();
        Map<String, Object> r1 = new HashMap<>();
        r1.put("amount", 10);
        records.add(r1);
        
        Map<String, Object> r2 = new HashMap<>();
        r2.put("amount", 20);
        records.add(r2);
        
        Map<String, Object> r3 = new HashMap<>();
        r3.put("amount", 30);
        records.add(r3);
        
        // Pattern: Sum should return sum of all values
        Object result = aggregator.aggregate(records, "amount");
        assertEquals(60.0, result);
    }
}

