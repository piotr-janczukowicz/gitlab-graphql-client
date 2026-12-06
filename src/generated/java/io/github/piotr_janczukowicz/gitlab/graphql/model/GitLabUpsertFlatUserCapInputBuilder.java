package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpsertFlatUserCapInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private Double flatUserCap;
    private Boolean flatUserCapEnabled;
    private Double dailyCap;
    private Boolean dailyCapEnabled;
    private String organizationId;

    private GitLabUpsertFlatUserCapInputBuilder() {}

    public static GitLabUpsertFlatUserCapInputBuilder builder() {
        return new GitLabUpsertFlatUserCapInputBuilder();
    }

    public static GitLabUpsertFlatUserCapInputBuilder builder(final GitLabUpsertFlatUserCapInput from) {
        return new GitLabUpsertFlatUserCapInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .flatUserCap(from.flatUserCap())
                .flatUserCapEnabled(from.flatUserCapEnabled())
                .dailyCap(from.dailyCap())
                .dailyCapEnabled(from.dailyCapEnabled())
                .organizationId(from.organizationId());
    }

    public GitLabUpsertFlatUserCapInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpsertFlatUserCapInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabUpsertFlatUserCapInputBuilder flatUserCap(final Double flatUserCap) {
        this.flatUserCap = flatUserCap;
        return this;
    }

    public GitLabUpsertFlatUserCapInputBuilder flatUserCapEnabled(final Boolean flatUserCapEnabled) {
        this.flatUserCapEnabled = flatUserCapEnabled;
        return this;
    }

    public GitLabUpsertFlatUserCapInputBuilder dailyCap(final Double dailyCap) {
        this.dailyCap = dailyCap;
        return this;
    }

    public GitLabUpsertFlatUserCapInputBuilder dailyCapEnabled(final Boolean dailyCapEnabled) {
        this.dailyCapEnabled = dailyCapEnabled;
        return this;
    }

    public GitLabUpsertFlatUserCapInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabUpsertFlatUserCapInput build() {
        return new GitLabUpsertFlatUserCapInput(clientMutationId, namespacePath, flatUserCap, flatUserCapEnabled, dailyCap, dailyCapEnabled, organizationId);
    }
}
