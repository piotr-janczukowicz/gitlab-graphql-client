package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabGroupPackagesFilter(
        @Nullable GitLabPackageGroupSort sort,
        @Nullable String packageName,
        @Nullable GitLabPackageTypeEnum packageType,
        @Nullable String packageVersion,
        @Nullable GitLabPackageStatus status,
        @Nullable Boolean includeVersionless) {}
