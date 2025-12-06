package com.dataaggregator.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Configuration model for aggregation definitions.
 * 
 * Standard Pattern:
 * - aggregation.name: Unique name for this aggregation
 * - aggregation.groupBy: List of fields to group by
 * - aggregation.aggregations: List of aggregation specifications
 * 
 * Each aggregation spec follows this pattern:
 * - name: Output field name for the aggregated value
 * - function: One of "sum", "count", "avg", "min", "max"
 * - field: Field name to aggregate (required for all except "count")
 */
public class AggregationConfig {
    @JsonProperty("aggregation")
    private AggregationSpec aggregation;

    public AggregationSpec getAggregation() {
        return aggregation;
    }

    public void setAggregation(AggregationSpec aggregation) {
        this.aggregation = aggregation;
    }

    public static class AggregationSpec {
        @JsonProperty("name")
        private String name;

        @JsonProperty("groupBy")
        private List<String> groupBy;

        @JsonProperty("aggregations")
        private List<AggregationFunctionSpec> aggregations;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<String> getGroupBy() {
            return groupBy;
        }

        public void setGroupBy(List<String> groupBy) {
            this.groupBy = groupBy;
        }

        public List<AggregationFunctionSpec> getAggregations() {
            return aggregations;
        }

        public void setAggregations(List<AggregationFunctionSpec> aggregations) {
            this.aggregations = aggregations;
        }
    }

    /**
     * Aggregation function specification.
     * Pattern: name (output field), function (sum/count/avg/min/max), field (input field).
     */
    public static class AggregationFunctionSpec {
        @JsonProperty("name")
        private String name;

        @JsonProperty("function")
        private String function;

        @JsonProperty("field")
        private String field;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getFunction() {
            return function;
        }

        public void setFunction(String function) {
            this.function = function;
        }

        public String getField() {
            return field;
        }

        public void setField(String field) {
            this.field = field;
        }
    }

    // Convenience methods to access aggregation spec
    public String getName() {
        return aggregation != null ? aggregation.getName() : null;
    }

    public List<String> getGroupBy() {
        return aggregation != null ? aggregation.getGroupBy() : null;
    }

    public List<AggregationFunctionSpec> getAggregations() {
        return aggregation != null ? aggregation.getAggregations() : null;
    }
}

