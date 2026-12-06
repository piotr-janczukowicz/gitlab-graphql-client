package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationGroupsFilter(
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
        @Experimental @Nullable Boolean withKnowledgeGraphEnabled,
        @Experimental @Nullable Boolean withDuoAgentPlatformEnabled) {
    public GitLabOrganizationGroupsFilter {
        ids = ListUtils.copy(ids);
    }
}
