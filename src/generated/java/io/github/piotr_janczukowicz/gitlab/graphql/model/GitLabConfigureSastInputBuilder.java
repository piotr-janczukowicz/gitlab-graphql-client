package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabConfigureSastInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private GitLabSastCiConfigurationInput configuration;

    private GitLabConfigureSastInputBuilder() {}

    public static GitLabConfigureSastInputBuilder builder() {
        return new GitLabConfigureSastInputBuilder();
    }

    public static GitLabConfigureSastInputBuilder builder(final GitLabConfigureSastInput from) {
        return new GitLabConfigureSastInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .configuration(from.configuration());
    }

    public GitLabConfigureSastInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabConfigureSastInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabConfigureSastInputBuilder configuration(final GitLabSastCiConfigurationInput configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitLabConfigureSastInput build() {
        return new GitLabConfigureSastInput(clientMutationId, projectPath, configuration);
    }
}
