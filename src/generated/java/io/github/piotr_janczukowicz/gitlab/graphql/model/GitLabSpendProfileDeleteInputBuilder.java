package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSpendProfileDeleteInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String organizationId;
    private String id;

    private GitLabSpendProfileDeleteInputBuilder() {}

    public static GitLabSpendProfileDeleteInputBuilder builder() {
        return new GitLabSpendProfileDeleteInputBuilder();
    }

    public static GitLabSpendProfileDeleteInputBuilder builder(final GitLabSpendProfileDeleteInput from) {
        return new GitLabSpendProfileDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId())
                .id(from.id());
    }

    public GitLabSpendProfileDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSpendProfileDeleteInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSpendProfileDeleteInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSpendProfileDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSpendProfileDeleteInput build() {
        return new GitLabSpendProfileDeleteInput(clientMutationId, namespacePath, organizationId, id);
    }
}
