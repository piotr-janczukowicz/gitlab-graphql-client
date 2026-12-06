package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecretUpdateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String description;
    private String secret;
    private String environment;
    private String branch;
    private Integer rotationIntervalDays;
    private Integer metadataCas;

    private GitLabProjectSecretUpdateInputBuilder() {}

    public static GitLabProjectSecretUpdateInputBuilder builder() {
        return new GitLabProjectSecretUpdateInputBuilder();
    }

    public static GitLabProjectSecretUpdateInputBuilder builder(final GitLabProjectSecretUpdateInput from) {
        return new GitLabProjectSecretUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .description(from.description())
                .secret(from.secret())
                .environment(from.environment())
                .branch(from.branch())
                .rotationIntervalDays(from.rotationIntervalDays())
                .metadataCas(from.metadataCas());
    }

    public GitLabProjectSecretUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder rotationIntervalDays(final Integer rotationIntervalDays) {
        this.rotationIntervalDays = rotationIntervalDays;
        return this;
    }

    public GitLabProjectSecretUpdateInputBuilder metadataCas(final Integer metadataCas) {
        this.metadataCas = metadataCas;
        return this;
    }

    public GitLabProjectSecretUpdateInput build() {
        return new GitLabProjectSecretUpdateInput(clientMutationId, projectPath, name, description, secret, environment, branch, rotationIntervalDays, metadataCas);
    }
}
