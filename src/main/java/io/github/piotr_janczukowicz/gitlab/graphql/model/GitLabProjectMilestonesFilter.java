package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectMilestonesFilter(
        @Nullable GitLabTimeframe timeframe,
        @Nullable List<String> ids,
        @Nullable GitLabMilestoneStateEnum state,
        @Nullable String title,
        @Nullable String searchTitle,
        @Nullable Instant containingDate,
        @Nullable GitLabMilestoneSort sort,
        @Nullable Boolean includeAncestors) {
    public GitLabProjectMilestonesFilter {
        ids = ListUtils.copy(ids);
    }
}
