package com.dataaggregator.core;

import com.dataaggregator.config.AggregationConfig;
import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests demonstrating the standard aggregation pattern.
 * These tests show exactly how aggregations work.
 */
class AggregationEngineTest {
    @Test
    void testBasicAggregation() {
        // Pattern: Create config following standard structure
        AggregationConfig config = new AggregationConfig();
        AggregationConfig.AggregationSpec spec = new AggregationConfig.AggregationSpec();
        spec.setName("test");
        spec.setGroupBy(Arrays.asList("region"));
        
        AggregationConfig.AggregationFunctionSpec sumSpec = new AggregationConfig.AggregationFunctionSpec();
        sumSpec.setName("total");
        sumSpec.setFunction("sum");
        sumSpec.setField("amount");
        
        AggregationConfig.AggregationFunctionSpec countSpec = new AggregationConfig.AggregationFunctionSpec();
        countSpec.setName("count");
        countSpec.setFunction("count");
        countSpec.setField(null); // count doesn't need field
        
        spec.setAggregations(Arrays.asList(sumSpec, countSpec));
        config.setAggregation(spec);
        
        // Pattern: Create test data
        List<Map<String, Object>> records = new ArrayList<>();
        Map<String, Object> r1 = new HashMap<>();
        r1.put("region", "US");
        r1.put("amount", 100);
        records.add(r1);
        
        Map<String, Object> r2 = new HashMap<>();
        r2.put("region", "US");
        r2.put("amount", 200);
        records.add(r2);
        
        // Pattern: Run aggregation
        AggregationEngine engine = new AggregationEngine(config);
        List<AggregationResult> results = engine.aggregate(records);
        
        // Pattern: Verify results
        assertEquals(1, results.size());
        AggregationResult result = results.get(0);
        assertEquals("US", result.getGroupKeys().get("region"));
        assertEquals(300.0, result.getAggregatedValues().get("total"));
        assertEquals(2, result.getAggregatedValues().get("count"));
    }

    @Test
    void testMultiFieldGrouping() {
        // Pattern: Group by multiple fields
        AggregationConfig config = new AggregationConfig();
        AggregationConfig.AggregationSpec spec = new AggregationConfig.AggregationSpec();
        spec.setName("test");
        spec.setGroupBy(Arrays.asList("region", "product"));
        
        AggregationConfig.AggregationFunctionSpec avgSpec = new AggregationConfig.AggregationFunctionSpec();
        avgSpec.setName("avg_amount");
        avgSpec.setFunction("avg");
        avgSpec.setField("amount");
        
        spec.setAggregations(Arrays.asList(avgSpec));
        config.setAggregation(spec);
        
        List<Map<String, Object>> records = new ArrayList<>();
        Map<String, Object> r1 = new HashMap<>();
        r1.put("region", "US");
        r1.put("product", "A");
        r1.put("amount", 100);
        records.add(r1);
        
        Map<String, Object> r2 = new HashMap<>();
        r2.put("region", "US");
        r2.put("product", "B");
        r2.put("amount", 200);
        records.add(r2);
        
        AggregationEngine engine = new AggregationEngine(config);
        List<AggregationResult> results = engine.aggregate(records);
        
        // Pattern: Should have 2 groups (US-A and US-B)
        assertEquals(2, results.size());
    }
}

