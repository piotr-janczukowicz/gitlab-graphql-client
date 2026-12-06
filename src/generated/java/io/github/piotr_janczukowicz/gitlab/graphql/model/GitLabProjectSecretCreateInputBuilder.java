package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecretCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String description;
    private String secret;
    private String environment;
    private String branch;
    private Integer rotationIntervalDays;

    private GitLabProjectSecretCreateInputBuilder() {}

    public static GitLabProjectSecretCreateInputBuilder builder() {
        return new GitLabProjectSecretCreateInputBuilder();
    }

    public static GitLabProjectSecretCreateInputBuilder builder(final GitLabProjectSecretCreateInput from) {
        return new GitLabProjectSecretCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .description(from.description())
                .secret(from.secret())
                .environment(from.environment())
                .branch(from.branch())
                .rotationIntervalDays(from.rotationIntervalDays());
    }

    public GitLabProjectSecretCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecretCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecretCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectSecretCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSecretCreateInputBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitLabProjectSecretCreateInputBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectSecretCreateInputBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectSecretCreateInputBuilder rotationIntervalDays(final Integer rotationIntervalDays) {
        this.rotationIntervalDays = rotationIntervalDays;
        return this;
    }

    public GitLabProjectSecretCreateInput build() {
        return new GitLabProjectSecretCreateInput(clientMutationId, projectPath, name, description, secret, environment, branch, rotationIntervalDays);
    }
}
