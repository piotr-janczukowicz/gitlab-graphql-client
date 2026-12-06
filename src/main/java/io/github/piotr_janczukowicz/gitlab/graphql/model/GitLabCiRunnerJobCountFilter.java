package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabCiRunnerJobCountFilter(@Nullable List<GitLabCiJobStatus> statuses) {
    public GitLabCiRunnerJobCountFilter {
        statuses = ListUtils.copy(statuses);
    }
}
