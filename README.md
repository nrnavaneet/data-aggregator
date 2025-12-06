# Data Aggregator

Data Aggregator is a Java-based framework for aggregating data by grouping fields
and applying aggregation functions. It follows a clear pattern-based architecture
where aggregation strategies are defined in configuration files.

## Pattern Overview

All aggregations follow this standard pattern:

1. **Group By**: Specify one or more fields to group records
2. **Aggregate**: Apply aggregation functions (sum, count, avg, min, max) to numeric fields
3. **Output**: Results are written in JSON format with grouped keys and aggregated values

### Example Configuration Pattern

```yaml
aggregation:
  name: sales_by_region
  groupBy:
    - region
    - product_category
  aggregations:
    total_sales:
      function: sum
      field: amount
    transaction_count:
      function: count
    average_amount:
      function: avg
      field: amount
```

### Standard Aggregation Functions

- **sum**: Sum of numeric values in the field
- **count**: Count of records in the group
- **avg**: Average of numeric values
- **min**: Minimum value
- **max**: Maximum value

All functions follow the same pattern: specify `function` and `field` (except `count` which doesn't need a field).

## Usage

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.dataaggregator.core.AggregatorCLI" \
    -Dexec.args="--config configs/sales_aggregation.yaml --input docs/examples/sales_data.json"
```

## Architecture

The framework uses a clear pipeline:
1. Load configuration (YAML)
2. Read input data (JSON array)
3. Group records by specified fields
4. Apply aggregation functions to each group
5. Output aggregated results (JSON)

See `docs/ARCHITECTURE.md` for detailed patterns and `docs/AGGREGATION_PATTERNS.md` for examples.

## False Ambiguity Design

This codebase is designed for **False Ambiguity** scenarios. While requests like
"add aggregation for sales data" may seem vague, the correct implementation is
clear from:

- **Existing code patterns**: All aggregators follow the same structure
- **Configuration examples**: Sample configs show exact format
- **Documentation**: Detailed patterns in ARCHITECTURE.md
- **Code comments**: Inline comments specify exact behavior
- **Test examples**: Tests demonstrate the pattern

A good response should examine these sources and implement following the established
pattern without asking unnecessary questions.

## Known Limitations

- Error handling for file I/O operations is minimal (see TODO comments)
- Large file support not yet implemented (streaming parser needed)
- Output formats limited to JSON (CSV/Excel formatters planned)
- Null value handling in groupBy fields may need refinement

