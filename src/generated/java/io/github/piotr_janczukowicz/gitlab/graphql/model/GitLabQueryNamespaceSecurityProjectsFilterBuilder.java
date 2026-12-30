package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryNamespaceSecurityProjectsFilterBuilder {

    private String search;
    private List<GitLabVulnerabilityCountFilterInput> vulnerabilityCountFilters;
    private List<GitLabAnalyzerFilterInput> securityAnalyzerFilters;
    private List<GitLabAttributeFilterInput> attributeFilters;
    private Boolean hasScanners;
    private Boolean hasFailedOrWarning;
    private Boolean hasStale;
    private Boolean includeSubgroups;
    private GitLabSortableAnalyzerType sortBy;
    private GitLabScanProfileTriggerType triggerType;
    private Boolean hasTriageCoverage;
    private String securityScanProfileId;

    private GitLabQueryNamespaceSecurityProjectsFilterBuilder() {}

    public static GitLabQueryNamespaceSecurityProjectsFilterBuilder builder() {
        return new GitLabQueryNamespaceSecurityProjectsFilterBuilder();
    }

    public static GitLabQueryNamespaceSecurityProjectsFilterBuilder builder(final GitLabQueryNamespaceSecurityProjectsFilter from) {
        return new GitLabQueryNamespaceSecurityProjectsFilterBuilder()
                .search(from.search())
                .vulnerabilityCountFilters(from.vulnerabilityCountFilters())
                .securityAnalyzerFilters(from.securityAnalyzerFilters())
                .attributeFilters(from.attributeFilters())
                .hasScanners(from.hasScanners())
                .hasFailedOrWarning(from.hasFailedOrWarning())
                .hasStale(from.hasStale())
                .includeSubgroups(from.includeSubgroups())
                .sortBy(from.sortBy())
                .triggerType(from.triggerType())
                .hasTriageCoverage(from.hasTriageCoverage())
                .securityScanProfileId(from.securityScanProfileId());
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder vulnerabilityCountFilters(final List<GitLabVulnerabilityCountFilterInput> vulnerabilityCountFilters) {
        this.vulnerabilityCountFilters = vulnerabilityCountFilters;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder securityAnalyzerFilters(final List<GitLabAnalyzerFilterInput> securityAnalyzerFilters) {
        this.securityAnalyzerFilters = securityAnalyzerFilters;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder attributeFilters(final List<GitLabAttributeFilterInput> attributeFilters) {
        this.attributeFilters = attributeFilters;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder hasScanners(final Boolean hasScanners) {
        this.hasScanners = hasScanners;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder hasFailedOrWarning(final Boolean hasFailedOrWarning) {
        this.hasFailedOrWarning = hasFailedOrWarning;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder hasStale(final Boolean hasStale) {
        this.hasStale = hasStale;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder sortBy(final GitLabSortableAnalyzerType sortBy) {
        this.sortBy = sortBy;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder triggerType(final GitLabScanProfileTriggerType triggerType) {
        this.triggerType = triggerType;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder hasTriageCoverage(final Boolean hasTriageCoverage) {
        this.hasTriageCoverage = hasTriageCoverage;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilterBuilder securityScanProfileId(final String securityScanProfileId) {
        this.securityScanProfileId = securityScanProfileId;
        return this;
    }

    public GitLabQueryNamespaceSecurityProjectsFilter build() {
        return new GitLabQueryNamespaceSecurityProjectsFilter(search, vulnerabilityCountFilters, securityAnalyzerFilters, attributeFilters, hasScanners, hasFailedOrWarning, hasStale, includeSubgroups, sortBy, triggerType, hasTriageCoverage, securityScanProfileId);
    }
}
