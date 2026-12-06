package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdArtifactSourceInputBuilder {

    private String name;
    private String sourceRef;
    private GitLabJson sourceConfig;

    private GitLabCdArtifactSourceInputBuilder() {}

    public static GitLabCdArtifactSourceInputBuilder builder() {
        return new GitLabCdArtifactSourceInputBuilder();
    }

    public static GitLabCdArtifactSourceInputBuilder builder(final GitLabCdArtifactSourceInput from) {
        return new GitLabCdArtifactSourceInputBuilder()
                .name(from.name())
                .sourceRef(from.sourceRef())
                .sourceConfig(from.sourceConfig());
    }

    public GitLabCdArtifactSourceInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdArtifactSourceInputBuilder sourceRef(final String sourceRef) {
        this.sourceRef = sourceRef;
        return this;
    }

    public GitLabCdArtifactSourceInputBuilder sourceConfig(final GitLabJson sourceConfig) {
        this.sourceConfig = sourceConfig;
        return this;
    }

    public GitLabCdArtifactSourceInput build() {
        return new GitLabCdArtifactSourceInput(name, sourceRef, sourceConfig);
    }
}
