package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTerraformStateUnlockInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTerraformStateUnlockInputBuilder() {}

    public static GitLabTerraformStateUnlockInputBuilder builder() {
        return new GitLabTerraformStateUnlockInputBuilder();
    }

    public static GitLabTerraformStateUnlockInputBuilder builder(final GitLabTerraformStateUnlockInput from) {
        return new GitLabTerraformStateUnlockInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTerraformStateUnlockInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTerraformStateUnlockInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTerraformStateUnlockInput build() {
        return new GitLabTerraformStateUnlockInput(clientMutationId, id);
    }
}
