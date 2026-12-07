package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSpendProfileCreateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String organizationId;
    private String name;
    private Double sharedCap;
    private Boolean sharedCapEnabled;
    private Boolean isDefault;

    private GitLabSpendProfileCreateInputBuilder() {}

    public static GitLabSpendProfileCreateInputBuilder builder() {
        return new GitLabSpendProfileCreateInputBuilder();
    }

    public static GitLabSpendProfileCreateInputBuilder builder(final GitLabSpendProfileCreateInput from) {
        return new GitLabSpendProfileCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId())
                .name(from.name())
                .sharedCap(from.sharedCap())
                .sharedCapEnabled(from.sharedCapEnabled())
                .isDefault(from.isDefault());
    }

    public GitLabSpendProfileCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSpendProfileCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSpendProfileCreateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSpendProfileCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSpendProfileCreateInputBuilder sharedCap(final Double sharedCap) {
        this.sharedCap = sharedCap;
        return this;
    }

    public GitLabSpendProfileCreateInputBuilder sharedCapEnabled(final Boolean sharedCapEnabled) {
        this.sharedCapEnabled = sharedCapEnabled;
        return this;
    }

    public GitLabSpendProfileCreateInputBuilder isDefault(final Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public GitLabSpendProfileCreateInput build() {
        return new GitLabSpendProfileCreateInput(clientMutationId, namespacePath, organizationId, name, sharedCap, sharedCapEnabled, isDefault);
    }
}
