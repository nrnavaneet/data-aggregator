package com.dataaggregator.output;

import com.dataaggregator.core.AggregationResult;
import java.util.List;

/**
 * Interface for output formatters.
 * 
 * Pattern: Formatters convert AggregationResult lists to different output formats.
 * 
 * TODO: Implement CSV formatter
 * TODO: Implement Excel formatter
 * TODO: Add output file writing (currently only supports stdout)
 */
public interface OutputFormatter {
    /**
     * Format aggregation results.
     * @param results List of aggregation results
     * @return Formatted output string
     */
    String format(List<AggregationResult> results);
}

