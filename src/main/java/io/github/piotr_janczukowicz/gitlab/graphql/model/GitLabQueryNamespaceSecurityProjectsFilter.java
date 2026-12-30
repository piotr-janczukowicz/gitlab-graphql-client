package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabQueryNamespaceSecurityProjectsFilter(
        @Nullable String search,
        @Nullable List<GitLabVulnerabilityCountFilterInput> vulnerabilityCountFilters,
        @Nullable List<GitLabAnalyzerFilterInput> securityAnalyzerFilters,
        @Nullable List<GitLabAttributeFilterInput> attributeFilters,
        @Experimental @Nullable Boolean hasScanners,
        @Experimental @Nullable Boolean hasFailedOrWarning,
        @Experimental @Nullable Boolean hasStale,
        @Nullable Boolean includeSubgroups,
        @Experimental @Nullable GitLabSortableAnalyzerType sortBy,
        @Experimental @Nullable GitLabScanProfileTriggerType triggerType,
        @Experimental @Nullable Boolean hasTriageCoverage,
        @Experimental @Nullable String securityScanProfileId) {
    public GitLabQueryNamespaceSecurityProjectsFilter {
        vulnerabilityCountFilters = ListUtils.copy(vulnerabilityCountFilters);
        securityAnalyzerFilters = ListUtils.copy(securityAnalyzerFilters);
        attributeFilters = ListUtils.copy(attributeFilters);
    }
}
