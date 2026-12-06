package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupPackagesFilterBuilder {

    private GitLabPackageGroupSort sort;
    private String packageName;
    private GitLabPackageTypeEnum packageType;
    private String packageVersion;
    private GitLabPackageStatus status;
    private Boolean includeVersionless;

    private GitLabGroupPackagesFilterBuilder() {}

    public static GitLabGroupPackagesFilterBuilder builder() {
        return new GitLabGroupPackagesFilterBuilder();
    }

    public static GitLabGroupPackagesFilterBuilder builder(final GitLabGroupPackagesFilter from) {
        return new GitLabGroupPackagesFilterBuilder()
                .sort(from.sort())
                .packageName(from.packageName())
                .packageType(from.packageType())
                .packageVersion(from.packageVersion())
                .status(from.status())
                .includeVersionless(from.includeVersionless());
    }

    public GitLabGroupPackagesFilterBuilder sort(final GitLabPackageGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupPackagesFilterBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitLabGroupPackagesFilterBuilder packageType(final GitLabPackageTypeEnum packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabGroupPackagesFilterBuilder packageVersion(final String packageVersion) {
        this.packageVersion = packageVersion;
        return this;
    }

    public GitLabGroupPackagesFilterBuilder status(final GitLabPackageStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupPackagesFilterBuilder includeVersionless(final Boolean includeVersionless) {
        this.includeVersionless = includeVersionless;
        return this;
    }

    public GitLabGroupPackagesFilter build() {
        return new GitLabGroupPackagesFilter(sort, packageName, packageType, packageVersion, status, includeVersionless);
    }
}
