package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectNewMergeRequestPipelinesFilter(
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
        @Nullable String targetBranch,
        @Nullable String targetProjectPath) {
    public GitLabProjectNewMergeRequestPipelinesFilter {
        ids = ListUtils.copy(ids);
    }
}
