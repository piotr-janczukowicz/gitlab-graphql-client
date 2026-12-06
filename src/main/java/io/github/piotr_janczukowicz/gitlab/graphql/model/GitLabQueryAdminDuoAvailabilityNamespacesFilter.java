package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAdminDuoAvailabilityNamespacesFilter(
        @Nullable String parentId,
        @Nullable Boolean includeDescendants,
        @Nullable Boolean adminLocked,
        @Nullable List<GitLabDuoAvailability> duoAvailability,
        @Nullable String search) {
    public GitLabQueryAdminDuoAvailabilityNamespacesFilter {
        duoAvailability = ListUtils.copy(duoAvailability);
    }
}
