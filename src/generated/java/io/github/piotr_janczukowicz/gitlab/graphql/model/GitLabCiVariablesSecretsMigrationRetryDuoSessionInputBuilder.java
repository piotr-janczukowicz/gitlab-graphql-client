package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String sessionId;

    private GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder() {}

    public static GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder builder() {
        return new GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder();
    }

    public static GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder builder(final GitLabCiVariablesSecretsMigrationRetryDuoSessionInput from) {
        return new GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .sessionId(from.sessionId());
    }

    public GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationRetryDuoSessionInputBuilder sessionId(final String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public GitLabCiVariablesSecretsMigrationRetryDuoSessionInput build() {
        return new GitLabCiVariablesSecretsMigrationRetryDuoSessionInput(clientMutationId, projectPath, sessionId);
    }
}
