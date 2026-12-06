package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTerraformStateLockInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTerraformStateLockInputBuilder() {}

    public static GitLabTerraformStateLockInputBuilder builder() {
        return new GitLabTerraformStateLockInputBuilder();
    }

    public static GitLabTerraformStateLockInputBuilder builder(final GitLabTerraformStateLockInput from) {
        return new GitLabTerraformStateLockInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTerraformStateLockInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTerraformStateLockInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTerraformStateLockInput build() {
        return new GitLabTerraformStateLockInput(clientMutationId, id);
    }
}
