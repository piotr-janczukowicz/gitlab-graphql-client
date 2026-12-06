package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabQueryJobsFilter(
        @Nullable List<GitLabCiJobStatus> statuses,
        @Experimental @Nullable List<GitLabCiRunnerType> runnerTypes,
        @Experimental @Nullable String compatibleRunnerId,
        @Experimental @Nullable GitLabCiJobFailureReason failureReason) {
    public GitLabQueryJobsFilter {
        statuses = ListUtils.copy(statuses);
        runnerTypes = ListUtils.copy(runnerTypes);
    }
}
