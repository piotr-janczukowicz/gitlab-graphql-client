package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPipelinesAggregationResponseTotalCountFilter(
        @Nullable List<String> source, @Nullable List<String> status) {
    public GitLabPipelinesAggregationResponseTotalCountFilter {
        source = ListUtils.copy(source);
        status = ListUtils.copy(status);
    }
}
