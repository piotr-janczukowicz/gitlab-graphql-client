package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTerraformStateDeletePermanentlyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTerraformStateDeletePermanentlyInputBuilder() {}

    public static GitLabTerraformStateDeletePermanentlyInputBuilder builder() {
        return new GitLabTerraformStateDeletePermanentlyInputBuilder();
    }

    public static GitLabTerraformStateDeletePermanentlyInputBuilder builder(final GitLabTerraformStateDeletePermanentlyInput from) {
        return new GitLabTerraformStateDeletePermanentlyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTerraformStateDeletePermanentlyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTerraformStateDeletePermanentlyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTerraformStateDeletePermanentlyInput build() {
        return new GitLabTerraformStateDeletePermanentlyInput(clientMutationId, id);
    }
}
