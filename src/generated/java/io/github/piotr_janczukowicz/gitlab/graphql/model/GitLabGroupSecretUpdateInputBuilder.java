package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecretUpdateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String name;
    private String description;
    private String secret;
    private String environment;
    private Boolean isProtected;
    private Integer rotationIntervalDays;
    private Integer metadataCas;

    private GitLabGroupSecretUpdateInputBuilder() {}

    public static GitLabGroupSecretUpdateInputBuilder builder() {
        return new GitLabGroupSecretUpdateInputBuilder();
    }

    public static GitLabGroupSecretUpdateInputBuilder builder(final GitLabGroupSecretUpdateInput from) {
        return new GitLabGroupSecretUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .name(from.name())
                .description(from.description())
                .secret(from.secret())
                .environment(from.environment())
                .isProtected(from.isProtected())
                .rotationIntervalDays(from.rotationIntervalDays())
                .metadataCas(from.metadataCas());
    }

    public GitLabGroupSecretUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder rotationIntervalDays(final Integer rotationIntervalDays) {
        this.rotationIntervalDays = rotationIntervalDays;
        return this;
    }

    public GitLabGroupSecretUpdateInputBuilder metadataCas(final Integer metadataCas) {
        this.metadataCas = metadataCas;
        return this;
    }

    public GitLabGroupSecretUpdateInput build() {
        return new GitLabGroupSecretUpdateInput(clientMutationId, groupPath, name, description, secret, environment, isProtected, rotationIntervalDays, metadataCas);
    }
}
