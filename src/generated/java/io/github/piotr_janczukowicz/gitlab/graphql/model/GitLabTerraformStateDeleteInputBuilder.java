package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTerraformStateDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTerraformStateDeleteInputBuilder() {}

    public static GitLabTerraformStateDeleteInputBuilder builder() {
        return new GitLabTerraformStateDeleteInputBuilder();
    }

    public static GitLabTerraformStateDeleteInputBuilder builder(final GitLabTerraformStateDeleteInput from) {
        return new GitLabTerraformStateDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTerraformStateDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTerraformStateDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTerraformStateDeleteInput build() {
        return new GitLabTerraformStateDeleteInput(clientMutationId, id);
    }
}
