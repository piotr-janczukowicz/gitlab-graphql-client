package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDevfileValidateInputBuilder {

    private String clientMutationId;
    private String devfileYaml;

    private GitLabDevfileValidateInputBuilder() {}

    public static GitLabDevfileValidateInputBuilder builder() {
        return new GitLabDevfileValidateInputBuilder();
    }

    public static GitLabDevfileValidateInputBuilder builder(final GitLabDevfileValidateInput from) {
        return new GitLabDevfileValidateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .devfileYaml(from.devfileYaml());
    }

    public GitLabDevfileValidateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDevfileValidateInputBuilder devfileYaml(final String devfileYaml) {
        this.devfileYaml = devfileYaml;
        return this;
    }

    public GitLabDevfileValidateInput build() {
        return new GitLabDevfileValidateInput(clientMutationId, devfileYaml);
    }
}
