package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCdServiceInputBuilder {

    private String name;
    private String description;
    private List<GitLabCdArtifactSourceInput> artifactSources;

    private GitLabCdServiceInputBuilder() {}

    public static GitLabCdServiceInputBuilder builder() {
        return new GitLabCdServiceInputBuilder();
    }

    public static GitLabCdServiceInputBuilder builder(final GitLabCdServiceInput from) {
        return new GitLabCdServiceInputBuilder()
                .name(from.name())
                .description(from.description())
                .artifactSources(from.artifactSources());
    }

    public GitLabCdServiceInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdServiceInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdServiceInputBuilder artifactSources(final List<GitLabCdArtifactSourceInput> artifactSources) {
        this.artifactSources = artifactSources;
        return this;
    }

    public GitLabCdServiceInput build() {
        return new GitLabCdServiceInput(name, description, artifactSources);
    }
}
