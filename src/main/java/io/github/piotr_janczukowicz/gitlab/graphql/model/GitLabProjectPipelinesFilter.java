package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectPipelinesFilter(
        @Nullable GitLabPipelineStatusEnum status,
        @Nullable GitLabPipelineScopeEnum scope,
        @Nullable String ref,
        @Nullable GitLabRefType refType,
        @Nullable String sha,
        @Nullable String source,
        @Nullable List<String> ids,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Nullable String username,
        @Experimental @Nullable String name) {
    public GitLabProjectPipelinesFilter {
        ids = ListUtils.copy(ids);
    }
}
