package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrbitGroupsFilter(
        @Nullable List<String> ids,
        @Experimental @Nullable GitLabBaseGroupsResolverNegatedParams not,
        @Nullable Boolean topLevelOnly,
        @Nullable Boolean ownedOnly,
        @Nullable String search,
        @Nullable String sort,
        @Nullable String parentPath,
        @Nullable Boolean includeSubgroups,
        @Nullable GitLabVisibilityLevelsEnum visibilityLevel,
        @Nullable Boolean allAvailable,
        @Nullable LocalDate markedForDeletionOn,
        @Nullable Boolean active,
        @Nullable Boolean aimedForDeletion,
        @Nullable Boolean enabled) {
    public GitLabOrbitGroupsFilter {
        ids = ListUtils.copy(ids);
    }
}
