package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectJobsFilter(
        @Nullable List<GitLabCiJobStatus> statuses,
        @Nullable Boolean withArtifacts,
        @Experimental @Nullable String name,
        @Experimental @Nullable List<GitLabCiJobSource> sources,
        @Nullable GitLabCiJobKind kind,
        @Nullable String pipelineIid) {
    public GitLabProjectJobsFilter {
        statuses = ListUtils.copy(statuses);
        sources = ListUtils.copy(sources);
    }
}
