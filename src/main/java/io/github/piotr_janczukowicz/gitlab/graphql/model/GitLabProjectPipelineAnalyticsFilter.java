package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectPipelineAnalyticsFilter(
        @Nullable GitLabCiPipelineSources source,
        @Nullable String ref,
        @Nullable Instant fromTime,
        @Nullable Instant toTime,
        @Experimental @Nullable List<String> subgroupFullPaths,
        @Experimental @Nullable String nameSearch) {
    public GitLabProjectPipelineAnalyticsFilter {
        subgroupFullPaths = ListUtils.copy(subgroupFullPaths);
    }
}
