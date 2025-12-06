# Aggregation Patterns Reference

## Standard Pattern

All aggregations in this framework follow the same pattern. This document
provides detailed examples to make the pattern clear.

## Configuration Pattern

### Basic Structure

```yaml
aggregation:
  name: <unique_name>
  groupBy:
    - <field_to_group_by>
  aggregations:
    - name: <output_field>
      function: <function_name>
      field: <input_field>
```

### Complete Example

```yaml
aggregation:
  name: sales_summary
  groupBy:
    - region
    - product
  aggregations:
    - name: total_revenue
      function: sum
      field: amount
    - name: order_count
      function: count
      field: null
    - name: avg_order_value
      function: avg
      field: amount
```

## Function Patterns

### Sum Pattern

```yaml
- name: total_sales
  function: sum
  field: amount
```

**Behavior**: Sums all values of `amount` field in each group.

### Count Pattern

```yaml
- name: record_count
  function: count
  field: null
```

**Behavior**: Counts number of records in each group. `field` is ignored.

### Average Pattern

```yaml
- name: average_price
  function: avg
  field: price
```

**Behavior**: Calculates average of `price` field values in each group.

### Min/Max Pattern

```yaml
- name: lowest_price
  function: min
  field: price

- name: highest_price
  function: max
  field: price
```

**Behavior**: Finds minimum/maximum value of `price` field in each group.

## Grouping Patterns

### Single Field Grouping

```yaml
groupBy:
  - region
```

Groups records by `region` field value.

### Multiple Field Grouping

```yaml
groupBy:
  - region
  - product_category
  - month
```

Groups records by combination of all three fields. Each unique combination
creates a separate group.

## Output Pattern

For input:
```json
[
  {"region": "US", "product": "A", "amount": 100},
  {"region": "US", "product": "A", "amount": 200},
  {"region": "EU", "product": "A", "amount": 150}
]
```

With config:
```yaml
groupBy: ["region", "product"]
aggregations:
  - name: total
    function: sum
    field: amount
```

Output:
```json
[
  {"region": "US", "product": "A", "total": 300},
  {"region": "EU", "product": "A", "total": 150}
]
```

## Implementation Pattern

When implementing a new aggregation:

1. **Follow the config structure exactly** - use the same YAML format
2. **Use existing functions** - sum, count, avg, min, max
3. **Match the output format** - group keys + aggregated values
4. **See code comments** - all classes document the pattern
5. **Check tests** - tests show exact usage

The pattern is consistent throughout the codebase - any deviation is incorrect.

