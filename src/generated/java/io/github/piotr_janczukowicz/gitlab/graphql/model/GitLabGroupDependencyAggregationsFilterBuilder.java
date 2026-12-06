package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupDependencyAggregationsFilterBuilder {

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
    private Integer projectCountMin;
    private Integer projectCountMax;
    private List<String> projectIds;

    private GitLabGroupDependencyAggregationsFilterBuilder() {}

    public static GitLabGroupDependencyAggregationsFilterBuilder builder() {
        return new GitLabGroupDependencyAggregationsFilterBuilder();
    }

    public static GitLabGroupDependencyAggregationsFilterBuilder builder(final GitLabGroupDependencyAggregationsFilter from) {
        return new GitLabGroupDependencyAggregationsFilterBuilder()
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
                .malware(from.malware())
                .projectCountMin(from.projectCountMin())
                .projectCountMax(from.projectCountMax())
                .projectIds(from.projectIds());
    }

    public GitLabGroupDependencyAggregationsFilterBuilder sort(final GitLabDependencySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder packageManagers(final List<GitLabPackageManager> packageManagers) {
        this.packageManagers = packageManagers;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder componentNames(final List<String> componentNames) {
        this.componentNames = componentNames;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder componentIds(final List<String> componentIds) {
        this.componentIds = componentIds;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder sourceTypes(final List<GitLabSbomSourceType> sourceTypes) {
        this.sourceTypes = sourceTypes;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder componentVersions(final List<String> componentVersions) {
        this.componentVersions = componentVersions;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder licenses(final List<String> licenses) {
        this.licenses = licenses;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder notComponentVersions(final List<String> notComponentVersions) {
        this.notComponentVersions = notComponentVersions;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder policyViolations(final List<GitLabPolicyViolations> policyViolations) {
        this.policyViolations = policyViolations;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder trackedRefIds(final List<String> trackedRefIds) {
        this.trackedRefIds = trackedRefIds;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder trackedRefsScope(final GitLabSecurityTrackedRefScope trackedRefsScope) {
        this.trackedRefsScope = trackedRefsScope;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder malware(final Boolean malware) {
        this.malware = malware;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder projectCountMin(final Integer projectCountMin) {
        this.projectCountMin = projectCountMin;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder projectCountMax(final Integer projectCountMax) {
        this.projectCountMax = projectCountMax;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupDependencyAggregationsFilter build() {
        return new GitLabGroupDependencyAggregationsFilter(sort, packageManagers, componentNames, componentIds, sourceTypes, componentVersions, licenses, notComponentVersions, policyViolations, trackedRefIds, trackedRefsScope, malware, projectCountMin, projectCountMax, projectIds);
    }
}
