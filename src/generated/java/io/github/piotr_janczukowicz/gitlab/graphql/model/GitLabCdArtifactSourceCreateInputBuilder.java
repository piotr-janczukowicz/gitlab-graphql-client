package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdArtifactSourceCreateInputBuilder {

    private String clientMutationId;
    private String serviceId;
    private String name;
    private String sourceRef;
    private GitLabJson sourceConfig;

    private GitLabCdArtifactSourceCreateInputBuilder() {}

    public static GitLabCdArtifactSourceCreateInputBuilder builder() {
        return new GitLabCdArtifactSourceCreateInputBuilder();
    }

    public static GitLabCdArtifactSourceCreateInputBuilder builder(final GitLabCdArtifactSourceCreateInput from) {
        return new GitLabCdArtifactSourceCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .serviceId(from.serviceId())
                .name(from.name())
                .sourceRef(from.sourceRef())
                .sourceConfig(from.sourceConfig());
    }

    public GitLabCdArtifactSourceCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdArtifactSourceCreateInputBuilder serviceId(final String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public GitLabCdArtifactSourceCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdArtifactSourceCreateInputBuilder sourceRef(final String sourceRef) {
        this.sourceRef = sourceRef;
        return this;
    }

    public GitLabCdArtifactSourceCreateInputBuilder sourceConfig(final GitLabJson sourceConfig) {
        this.sourceConfig = sourceConfig;
        return this;
    }

    public GitLabCdArtifactSourceCreateInput build() {
        return new GitLabCdArtifactSourceCreateInput(clientMutationId, serviceId, name, sourceRef, sourceConfig);
    }
}
