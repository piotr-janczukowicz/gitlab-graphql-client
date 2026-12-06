package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdApplicationRolloutsFilter(
        @Nullable List<GitLabCdRolloutStatus> statuses,
        @Nullable String search) {
    public GitLabCdApplicationRolloutsFilter {
        statuses = ListUtils.copy(statuses);
    }
}
