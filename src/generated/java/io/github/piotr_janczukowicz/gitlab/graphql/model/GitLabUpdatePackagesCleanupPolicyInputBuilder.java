package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabUpdatePackagesCleanupPolicyInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum keepNDuplicatedPackageFiles;
    private OptionalNull<Integer> deleteGenericPackagesNotDownloadedInDays;

    private GitLabUpdatePackagesCleanupPolicyInputBuilder() {}

    public static GitLabUpdatePackagesCleanupPolicyInputBuilder builder() {
        return new GitLabUpdatePackagesCleanupPolicyInputBuilder();
    }

    public static GitLabUpdatePackagesCleanupPolicyInputBuilder builder(final GitLabUpdatePackagesCleanupPolicyInput from) {
        return new GitLabUpdatePackagesCleanupPolicyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .keepNDuplicatedPackageFiles(from.keepNDuplicatedPackageFiles())
                .deleteGenericPackagesNotDownloadedInDays(from.deleteGenericPackagesNotDownloadedInDays());
    }

    public GitLabUpdatePackagesCleanupPolicyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdatePackagesCleanupPolicyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUpdatePackagesCleanupPolicyInputBuilder keepNDuplicatedPackageFiles(final GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum keepNDuplicatedPackageFiles) {
        this.keepNDuplicatedPackageFiles = keepNDuplicatedPackageFiles;
        return this;
    }

    public GitLabUpdatePackagesCleanupPolicyInputBuilder deleteGenericPackagesNotDownloadedInDays(final OptionalNull<Integer> deleteGenericPackagesNotDownloadedInDays) {
        this.deleteGenericPackagesNotDownloadedInDays = deleteGenericPackagesNotDownloadedInDays;
        return this;
    }

    public GitLabUpdatePackagesCleanupPolicyInput build() {
        return new GitLabUpdatePackagesCleanupPolicyInput(clientMutationId, projectPath, keepNDuplicatedPackageFiles, deleteGenericPackagesNotDownloadedInDays);
    }
}
