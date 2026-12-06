package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupDoraProjectsFilterBuilder {

    private Boolean includeSubgroups;
    private Boolean includeSiblingProjects;
    private Boolean includeArchived;
    private Boolean notAimedForDeletion;
    private String search;
    private GitLabNamespaceProjectSort sort;
    private List<String> ids;
    private Boolean withIssuesEnabled;
    private Boolean withMergeRequestsEnabled;
    private Boolean withNamespaceDomainPages;
    private Boolean archivedOnly;
    private GitLabComplianceFrameworkFilters complianceFrameworkFilters;
    private Boolean hasCodeCoverage;
    private Boolean hasVulnerabilities;
    private String sbomComponentId;

    private GitLabGroupDoraProjectsFilterBuilder() {}

    public static GitLabGroupDoraProjectsFilterBuilder builder() {
        return new GitLabGroupDoraProjectsFilterBuilder();
    }

    public static GitLabGroupDoraProjectsFilterBuilder builder(final GitLabGroupDoraProjectsFilter from) {
        return new GitLabGroupDoraProjectsFilterBuilder()
                .includeSubgroups(from.includeSubgroups())
                .includeSiblingProjects(from.includeSiblingProjects())
                .includeArchived(from.includeArchived())
                .notAimedForDeletion(from.notAimedForDeletion())
                .search(from.search())
                .sort(from.sort())
                .ids(from.ids())
                .withIssuesEnabled(from.withIssuesEnabled())
                .withMergeRequestsEnabled(from.withMergeRequestsEnabled())
                .withNamespaceDomainPages(from.withNamespaceDomainPages())
                .archivedOnly(from.archivedOnly())
                .complianceFrameworkFilters(from.complianceFrameworkFilters())
                .hasCodeCoverage(from.hasCodeCoverage())
                .hasVulnerabilities(from.hasVulnerabilities())
                .sbomComponentId(from.sbomComponentId());
    }

    public GitLabGroupDoraProjectsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder includeSiblingProjects(final Boolean includeSiblingProjects) {
        this.includeSiblingProjects = includeSiblingProjects;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder notAimedForDeletion(final Boolean notAimedForDeletion) {
        this.notAimedForDeletion = notAimedForDeletion;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder sort(final GitLabNamespaceProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder withNamespaceDomainPages(final Boolean withNamespaceDomainPages) {
        this.withNamespaceDomainPages = withNamespaceDomainPages;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder archivedOnly(final Boolean archivedOnly) {
        this.archivedOnly = archivedOnly;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder complianceFrameworkFilters(final GitLabComplianceFrameworkFilters complianceFrameworkFilters) {
        this.complianceFrameworkFilters = complianceFrameworkFilters;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder hasCodeCoverage(final Boolean hasCodeCoverage) {
        this.hasCodeCoverage = hasCodeCoverage;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder hasVulnerabilities(final Boolean hasVulnerabilities) {
        this.hasVulnerabilities = hasVulnerabilities;
        return this;
    }

    public GitLabGroupDoraProjectsFilterBuilder sbomComponentId(final String sbomComponentId) {
        this.sbomComponentId = sbomComponentId;
        return this;
    }

    public GitLabGroupDoraProjectsFilter build() {
        return new GitLabGroupDoraProjectsFilter(includeSubgroups, includeSiblingProjects, includeArchived, notAimedForDeletion, search, sort, ids, withIssuesEnabled, withMergeRequestsEnabled, withNamespaceDomainPages, archivedOnly, complianceFrameworkFilters, hasCodeCoverage, hasVulnerabilities, sbomComponentId);
    }
}
