package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupDoraProjectsFilter(
        @Nullable Boolean includeSubgroups,
        @Experimental @Nullable Boolean includeSiblingProjects,
        @Nullable Boolean includeArchived,
        @Nullable Boolean notAimedForDeletion,
        @Nullable String search,
        @Nullable GitLabNamespaceProjectSort sort,
        @Nullable List<String> ids,
        @Nullable Boolean withIssuesEnabled,
        @Nullable Boolean withMergeRequestsEnabled,
        @Nullable Boolean withNamespaceDomainPages,
        @Nullable Boolean archivedOnly,
        @Nullable GitLabComplianceFrameworkFilters complianceFrameworkFilters,
        @Nullable Boolean hasCodeCoverage,
        @Nullable Boolean hasVulnerabilities,
        @Nullable String sbomComponentId) {
    public GitLabGroupDoraProjectsFilter {
        ids = ListUtils.copy(ids);
    }
}
