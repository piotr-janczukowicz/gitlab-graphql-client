package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRunnersRegistrationTokenResetInputBuilder {

    private String clientMutationId;
    private GitLabCiRunnerType type;
    private String id;

    private GitLabRunnersRegistrationTokenResetInputBuilder() {}

    public static GitLabRunnersRegistrationTokenResetInputBuilder builder() {
        return new GitLabRunnersRegistrationTokenResetInputBuilder();
    }

    public static GitLabRunnersRegistrationTokenResetInputBuilder builder(final GitLabRunnersRegistrationTokenResetInput from) {
        return new GitLabRunnersRegistrationTokenResetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .type(from.type())
                .id(from.id());
    }

    public GitLabRunnersRegistrationTokenResetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnersRegistrationTokenResetInputBuilder type(final GitLabCiRunnerType type) {
        this.type = type;
        return this;
    }

    public GitLabRunnersRegistrationTokenResetInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabRunnersRegistrationTokenResetInput build() {
        return new GitLabRunnersRegistrationTokenResetInput(clientMutationId, type, id);
    }
}
