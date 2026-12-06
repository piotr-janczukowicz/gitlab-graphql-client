package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupDependencyAggregationsFilter(
        @Nullable GitLabDependencySort sort,
        @Nullable List<GitLabPackageManager> packageManagers,
        @Nullable List<String> componentNames,
        @Nullable List<String> componentIds,
        @Nullable List<GitLabSbomSourceType> sourceTypes,
        @Nullable List<String> componentVersions,
        @Experimental @Nullable List<String> licenses,
        @Experimental @Nullable List<String> notComponentVersions,
        @Experimental @Nullable List<GitLabPolicyViolations> policyViolations,
        @Experimental @Nullable List<String> trackedRefIds,
        @Experimental @Nullable GitLabSecurityTrackedRefScope trackedRefsScope,
        @Nullable Boolean malware,
        @Nullable Integer projectCountMin,
        @Nullable Integer projectCountMax,
        @Experimental @Nullable List<String> projectIds) {
    public GitLabGroupDependencyAggregationsFilter {
        packageManagers = ListUtils.copy(packageManagers);
        componentNames = ListUtils.copy(componentNames);
        componentIds = ListUtils.copy(componentIds);
        sourceTypes = ListUtils.copy(sourceTypes);
        componentVersions = ListUtils.copy(componentVersions);
        licenses = ListUtils.copy(licenses);
        notComponentVersions = ListUtils.copy(notComponentVersions);
        policyViolations = ListUtils.copy(policyViolations);
        trackedRefIds = ListUtils.copy(trackedRefIds);
        projectIds = ListUtils.copy(projectIds);
    }
}
