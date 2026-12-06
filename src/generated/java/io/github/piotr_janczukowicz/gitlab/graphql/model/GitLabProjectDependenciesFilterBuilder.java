package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectDependenciesFilterBuilder {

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

    private GitLabProjectDependenciesFilterBuilder() {}

    public static GitLabProjectDependenciesFilterBuilder builder() {
        return new GitLabProjectDependenciesFilterBuilder();
    }

    public static GitLabProjectDependenciesFilterBuilder builder(final GitLabProjectDependenciesFilter from) {
        return new GitLabProjectDependenciesFilterBuilder()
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

    public GitLabProjectDependenciesFilterBuilder sort(final GitLabDependencySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder packageManagers(final List<GitLabPackageManager> packageManagers) {
        this.packageManagers = packageManagers;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder componentNames(final List<String> componentNames) {
        this.componentNames = componentNames;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder componentIds(final List<String> componentIds) {
        this.componentIds = componentIds;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder sourceTypes(final List<GitLabSbomSourceType> sourceTypes) {
        this.sourceTypes = sourceTypes;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder componentVersions(final List<String> componentVersions) {
        this.componentVersions = componentVersions;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder licenses(final List<String> licenses) {
        this.licenses = licenses;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder notComponentVersions(final List<String> notComponentVersions) {
        this.notComponentVersions = notComponentVersions;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder policyViolations(final List<GitLabPolicyViolations> policyViolations) {
        this.policyViolations = policyViolations;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder trackedRefIds(final List<String> trackedRefIds) {
        this.trackedRefIds = trackedRefIds;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder trackedRefsScope(final GitLabSecurityTrackedRefScope trackedRefsScope) {
        this.trackedRefsScope = trackedRefsScope;
        return this;
    }

    public GitLabProjectDependenciesFilterBuilder malware(final Boolean malware) {
        this.malware = malware;
        return this;
    }

    public GitLabProjectDependenciesFilter build() {
        return new GitLabProjectDependenciesFilter(sort, packageManagers, componentNames, componentIds, sourceTypes, componentVersions, licenses, notComponentVersions, policyViolations, trackedRefIds, trackedRefsScope, malware);
    }
}
