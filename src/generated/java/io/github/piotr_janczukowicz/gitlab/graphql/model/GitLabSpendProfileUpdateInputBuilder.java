package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabSpendProfileUpdateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String organizationId;
    private String id;
    private String name;
    private OptionalNull<Double> sharedCap;
    private Boolean sharedCapEnabled;

    private GitLabSpendProfileUpdateInputBuilder() {}

    public static GitLabSpendProfileUpdateInputBuilder builder() {
        return new GitLabSpendProfileUpdateInputBuilder();
    }

    public static GitLabSpendProfileUpdateInputBuilder builder(final GitLabSpendProfileUpdateInput from) {
        return new GitLabSpendProfileUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId())
                .id(from.id())
                .name(from.name())
                .sharedCap(from.sharedCap())
                .sharedCapEnabled(from.sharedCapEnabled());
    }

    public GitLabSpendProfileUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSpendProfileUpdateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSpendProfileUpdateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSpendProfileUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSpendProfileUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSpendProfileUpdateInputBuilder sharedCap(final OptionalNull<Double> sharedCap) {
        this.sharedCap = sharedCap;
        return this;
    }

    public GitLabSpendProfileUpdateInputBuilder sharedCapEnabled(final Boolean sharedCapEnabled) {
        this.sharedCapEnabled = sharedCapEnabled;
        return this;
    }

    public GitLabSpendProfileUpdateInput build() {
        return new GitLabSpendProfileUpdateInput(clientMutationId, namespacePath, organizationId, id, name, sharedCap, sharedCapEnabled);
    }
}
