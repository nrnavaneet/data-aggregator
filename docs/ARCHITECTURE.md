# Data Aggregator Architecture

## Overview

Data Aggregator follows a clear, pattern-based architecture. All aggregations
follow the same standard pattern, making it easy to add new aggregations.

## Standard Aggregation Pattern

Every aggregation follows this exact pattern:

### 1. Configuration Structure

```yaml
aggregation:
  name: <aggregation_name>
  groupBy:
    - <field1>
    - <field2>
  aggregations:
    - name: <output_field_name>
      function: <function_name>
      field: <input_field_name>
```

### 2. Supported Functions

All functions follow the same interface pattern:

- **sum**: Sums numeric values in the specified field
  - Requires: `field` parameter
  - Returns: Double
  
- **count**: Counts records in the group
  - Requires: No `field` parameter (ignored if provided)
  - Returns: Integer
  
- **avg**: Averages numeric values
  - Requires: `field` parameter
  - Returns: Double
  
- **min**: Finds minimum value
  - Requires: `field` parameter
  - Returns: Double
  
- **max**: Finds maximum value
  - Requires: `field` parameter
  - Returns: Double

### 3. Processing Flow

1. **Group Records**: Records are grouped by the fields specified in `groupBy`
2. **Apply Functions**: For each group, all aggregation functions are applied
3. **Create Results**: Each group produces one `AggregationResult` with:
   - Group keys (values of groupBy fields)
   - Aggregated values (results of aggregation functions)

### 4. Output Format

Each result is a JSON object containing:
- All groupBy field values as keys
- All aggregated values as keys (using the `name` from aggregation spec)

Example:
```json
{
  "region": "US",
  "product_category": "Electronics",
  "total_sales": 3701.25,
  "transaction_count": 2,
  "average_amount": 1850.625
}
```

## Implementation Pattern

### Adding a New Aggregation Function

To add a new aggregation function, follow this pattern:

1. Create a class implementing `AggregationFunction`
2. Implement `aggregate(List<Map<String, Object>> records, String fieldName)`
3. Implement `getName()` returning the function name
4. Register in `AggregationEngine.initializeFunctions()`

Example pattern (see existing functions for reference):
- Extract field values from records
- Convert to numeric (if needed)
- Apply aggregation logic
- Return result

### Adding a New Aggregation Configuration

To add a new aggregation, follow this pattern:

1. Create YAML config file following the standard structure
2. Specify `groupBy` fields
3. Specify `aggregations` list with function specs
4. Use the config with `AggregationEngine`

## Code Examples

See `configs/sales_aggregation.yaml` for a complete configuration example.

See `src/test/java/com/dataaggregator/core/AggregationEngineTest.java` for
code examples demonstrating the pattern.

## False Ambiguity Design

This codebase is designed for **False Ambiguity** scenarios. While a request
like "add aggregation for customer data" may seem vague, the correct implementation
is clear from:

1. **Configuration Pattern**: `configs/sales_aggregation.yaml` shows exact format
2. **Code Comments**: All classes have detailed comments explaining the pattern
3. **Test Examples**: Tests demonstrate exactly how to use the framework
4. **Documentation**: This file and README explain the standard pattern

A good response should examine these sources and implement following the established
pattern without asking unnecessary questions.

