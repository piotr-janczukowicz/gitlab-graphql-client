package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupProjectsFilterBuilder {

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

    private GitLabGroupProjectsFilterBuilder() {}

    public static GitLabGroupProjectsFilterBuilder builder() {
        return new GitLabGroupProjectsFilterBuilder();
    }

    public static GitLabGroupProjectsFilterBuilder builder(final GitLabGroupProjectsFilter from) {
        return new GitLabGroupProjectsFilterBuilder()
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

    public GitLabGroupProjectsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder includeSiblingProjects(final Boolean includeSiblingProjects) {
        this.includeSiblingProjects = includeSiblingProjects;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder notAimedForDeletion(final Boolean notAimedForDeletion) {
        this.notAimedForDeletion = notAimedForDeletion;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder sort(final GitLabNamespaceProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder withNamespaceDomainPages(final Boolean withNamespaceDomainPages) {
        this.withNamespaceDomainPages = withNamespaceDomainPages;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder archivedOnly(final Boolean archivedOnly) {
        this.archivedOnly = archivedOnly;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder complianceFrameworkFilters(final GitLabComplianceFrameworkFilters complianceFrameworkFilters) {
        this.complianceFrameworkFilters = complianceFrameworkFilters;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder hasCodeCoverage(final Boolean hasCodeCoverage) {
        this.hasCodeCoverage = hasCodeCoverage;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder hasVulnerabilities(final Boolean hasVulnerabilities) {
        this.hasVulnerabilities = hasVulnerabilities;
        return this;
    }

    public GitLabGroupProjectsFilterBuilder sbomComponentId(final String sbomComponentId) {
        this.sbomComponentId = sbomComponentId;
        return this;
    }

    public GitLabGroupProjectsFilter build() {
        return new GitLabGroupProjectsFilter(includeSubgroups, includeSiblingProjects, includeArchived, notAimedForDeletion, search, sort, ids, withIssuesEnabled, withMergeRequestsEnabled, withNamespaceDomainPages, archivedOnly, complianceFrameworkFilters, hasCodeCoverage, hasVulnerabilities, sbomComponentId);
    }
}
