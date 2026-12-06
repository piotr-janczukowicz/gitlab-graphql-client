package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNamespaceProjectsFilterBuilder {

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

    private GitLabNamespaceProjectsFilterBuilder() {}

    public static GitLabNamespaceProjectsFilterBuilder builder() {
        return new GitLabNamespaceProjectsFilterBuilder();
    }

    public static GitLabNamespaceProjectsFilterBuilder builder(final GitLabNamespaceProjectsFilter from) {
        return new GitLabNamespaceProjectsFilterBuilder()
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

    public GitLabNamespaceProjectsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder includeSiblingProjects(final Boolean includeSiblingProjects) {
        this.includeSiblingProjects = includeSiblingProjects;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder notAimedForDeletion(final Boolean notAimedForDeletion) {
        this.notAimedForDeletion = notAimedForDeletion;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder sort(final GitLabNamespaceProjectSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder withNamespaceDomainPages(final Boolean withNamespaceDomainPages) {
        this.withNamespaceDomainPages = withNamespaceDomainPages;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder archivedOnly(final Boolean archivedOnly) {
        this.archivedOnly = archivedOnly;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder complianceFrameworkFilters(final GitLabComplianceFrameworkFilters complianceFrameworkFilters) {
        this.complianceFrameworkFilters = complianceFrameworkFilters;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder hasCodeCoverage(final Boolean hasCodeCoverage) {
        this.hasCodeCoverage = hasCodeCoverage;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder hasVulnerabilities(final Boolean hasVulnerabilities) {
        this.hasVulnerabilities = hasVulnerabilities;
        return this;
    }

    public GitLabNamespaceProjectsFilterBuilder sbomComponentId(final String sbomComponentId) {
        this.sbomComponentId = sbomComponentId;
        return this;
    }

    public GitLabNamespaceProjectsFilter build() {
        return new GitLabNamespaceProjectsFilter(includeSubgroups, includeSiblingProjects, includeArchived, notAimedForDeletion, search, sort, ids, withIssuesEnabled, withMergeRequestsEnabled, withNamespaceDomainPages, archivedOnly, complianceFrameworkFilters, hasCodeCoverage, hasVulnerabilities, sbomComponentId);
    }
}
