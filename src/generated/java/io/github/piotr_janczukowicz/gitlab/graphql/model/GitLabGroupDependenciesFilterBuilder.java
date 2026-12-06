package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupDependenciesFilterBuilder {

    private GitLabDependencySort sort;
    private List<GitLabPackageManager> packageManagers;
    private List<String> componentNames;
    private List<String> componentIds;
    private List<GitLabSbomSourceType> sourceTypes;
    private List<String> componentVersions;
    private List<String> licenses;
    private List<String> notComponentVersions;
    private List<GitLabPolicyViolations> policyViolations;
    private List<String> trackedRefIds;
    private GitLabSecurityTrackedRefScope trackedRefsScope;
    private Boolean malware;

    private GitLabGroupDependenciesFilterBuilder() {}

    public static GitLabGroupDependenciesFilterBuilder builder() {
        return new GitLabGroupDependenciesFilterBuilder();
    }

    public static GitLabGroupDependenciesFilterBuilder builder(final GitLabGroupDependenciesFilter from) {
        return new GitLabGroupDependenciesFilterBuilder()
                .sort(from.sort())
                .packageManagers(from.packageManagers())
                .componentNames(from.componentNames())
                .componentIds(from.componentIds())
                .sourceTypes(from.sourceTypes())
                .componentVersions(from.componentVersions())
                .licenses(from.licenses())
                .notComponentVersions(from.notComponentVersions())
                .policyViolations(from.policyViolations())
                .trackedRefIds(from.trackedRefIds())
                .trackedRefsScope(from.trackedRefsScope())
                .malware(from.malware());
    }

    public GitLabGroupDependenciesFilterBuilder sort(final GitLabDependencySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder packageManagers(final List<GitLabPackageManager> packageManagers) {
        this.packageManagers = packageManagers;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder componentNames(final List<String> componentNames) {
        this.componentNames = componentNames;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder componentIds(final List<String> componentIds) {
        this.componentIds = componentIds;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder sourceTypes(final List<GitLabSbomSourceType> sourceTypes) {
        this.sourceTypes = sourceTypes;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder componentVersions(final List<String> componentVersions) {
        this.componentVersions = componentVersions;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder licenses(final List<String> licenses) {
        this.licenses = licenses;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder notComponentVersions(final List<String> notComponentVersions) {
        this.notComponentVersions = notComponentVersions;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder policyViolations(final List<GitLabPolicyViolations> policyViolations) {
        this.policyViolations = policyViolations;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder trackedRefIds(final List<String> trackedRefIds) {
        this.trackedRefIds = trackedRefIds;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder trackedRefsScope(final GitLabSecurityTrackedRefScope trackedRefsScope) {
        this.trackedRefsScope = trackedRefsScope;
        return this;
    }

    public GitLabGroupDependenciesFilterBuilder malware(final Boolean malware) {
        this.malware = malware;
        return this;
    }

    public GitLabGroupDependenciesFilter build() {
        return new GitLabGroupDependenciesFilter(sort, packageManagers, componentNames, componentIds, sourceTypes, componentVersions, licenses, notComponentVersions, policyViolations, trackedRefIds, trackedRefsScope, malware);
    }
}
