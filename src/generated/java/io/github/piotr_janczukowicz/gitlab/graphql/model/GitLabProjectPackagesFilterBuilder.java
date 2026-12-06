package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesFilterBuilder {

    private GitLabPackageSort sort;
    private String packageName;
    private GitLabPackageTypeEnum packageType;
    private String packageVersion;
    private GitLabPackageStatus status;
    private Boolean includeVersionless;

    private GitLabProjectPackagesFilterBuilder() {}

    public static GitLabProjectPackagesFilterBuilder builder() {
        return new GitLabProjectPackagesFilterBuilder();
    }

    public static GitLabProjectPackagesFilterBuilder builder(final GitLabProjectPackagesFilter from) {
        return new GitLabProjectPackagesFilterBuilder()
                .sort(from.sort())
                .packageName(from.packageName())
                .packageType(from.packageType())
                .packageVersion(from.packageVersion())
                .status(from.status())
                .includeVersionless(from.includeVersionless());
    }

    public GitLabProjectPackagesFilterBuilder sort(final GitLabPackageSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPackagesFilterBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitLabProjectPackagesFilterBuilder packageType(final GitLabPackageTypeEnum packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabProjectPackagesFilterBuilder packageVersion(final String packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitLabProjectPackagesFilterBuilder status(final GitLabPackageStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPackagesFilterBuilder includeVersionless(final Boolean includeVersionless) {
        this.includeVersionless = includeVersionless;
        return this;
    }

    public GitLabProjectPackagesFilter build() {
        return new GitLabProjectPackagesFilter(sort, packageName, packageType, packageVersion, status, includeVersionless);
    }
}
