package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecretCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String name;
    private String description;
    private String secret;
    private String environment;
    private Boolean isProtected;
    private Integer rotationIntervalDays;

    private GitLabGroupSecretCreateInputBuilder() {}

    public static GitLabGroupSecretCreateInputBuilder builder() {
        return new GitLabGroupSecretCreateInputBuilder();
    }

    public static GitLabGroupSecretCreateInputBuilder builder(final GitLabGroupSecretCreateInput from) {
        return new GitLabGroupSecretCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .name(from.name())
                .description(from.description())
                .secret(from.secret())
                .environment(from.environment())
                .isProtected(from.isProtected())
                .rotationIntervalDays(from.rotationIntervalDays());
    }

    public GitLabGroupSecretCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSecretCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupSecretCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupSecretCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupSecretCreateInputBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitLabGroupSecretCreateInputBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabGroupSecretCreateInputBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabGroupSecretCreateInputBuilder rotationIntervalDays(final Integer rotationIntervalDays) {
        this.rotationIntervalDays = rotationIntervalDays;
        return this;
    }

    public GitLabGroupSecretCreateInput build() {
        return new GitLabGroupSecretCreateInput(clientMutationId, groupPath, name, description, secret, environment, isProtected, rotationIntervalDays);
    }
}
