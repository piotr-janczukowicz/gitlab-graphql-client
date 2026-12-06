package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private Boolean enabled;
    private Integer keepNDaysAfterDownload;
    private Integer cadence;
    private Boolean notifyOnSuccess;
    private Boolean notifyOnFailure;

    private GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder() {}

    public static GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder builder() {
        return new GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder();
    }

    public static GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder builder(final GitLabVirtualRegistriesCleanupPolicyUpsertInput from) {
        return new GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .enabled(from.enabled())
                .keepNDaysAfterDownload(from.keepNDaysAfterDownload())
                .cadence(from.cadence())
                .notifyOnSuccess(from.notifyOnSuccess())
                .notifyOnFailure(from.notifyOnFailure());
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder keepNDaysAfterDownload(final Integer keepNDaysAfterDownload) {
        this.keepNDaysAfterDownload = keepNDaysAfterDownload;
        return this;
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder cadence(final Integer cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder notifyOnSuccess(final Boolean notifyOnSuccess) {
        this.notifyOnSuccess = notifyOnSuccess;
        return this;
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInputBuilder notifyOnFailure(final Boolean notifyOnFailure) {
        this.notifyOnFailure = notifyOnFailure;
        return this;
    }

    public GitLabVirtualRegistriesCleanupPolicyUpsertInput build() {
        return new GitLabVirtualRegistriesCleanupPolicyUpsertInput(clientMutationId, fullPath, enabled, keepNDaysAfterDownload, cadence, notifyOnSuccess, notifyOnFailure);
    }
}
