package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSastCiConfigurationInputBuilder {

    private List<GitLabSastCiConfigurationEntityInput> global;
    private List<GitLabSastCiConfigurationEntityInput> pipeline;
    private List<GitLabSastCiConfigurationAnalyzersEntityInput> analyzers;

    private GitLabSastCiConfigurationInputBuilder() {}

    public static GitLabSastCiConfigurationInputBuilder builder() {
        return new GitLabSastCiConfigurationInputBuilder();
    }

    public static GitLabSastCiConfigurationInputBuilder builder(final GitLabSastCiConfigurationInput from) {
        return new GitLabSastCiConfigurationInputBuilder()
                .global(from.global())
                .pipeline(from.pipeline())
                .analyzers(from.analyzers());
    }

    public GitLabSastCiConfigurationInputBuilder global(final List<GitLabSastCiConfigurationEntityInput> global) {
        this.global = global;
        return this;
    }

    public GitLabSastCiConfigurationInputBuilder pipeline(final List<GitLabSastCiConfigurationEntityInput> pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public GitLabSastCiConfigurationInputBuilder analyzers(final List<GitLabSastCiConfigurationAnalyzersEntityInput> analyzers) {
        this.analyzers = analyzers;
        return this;
    }

    public GitLabSastCiConfigurationInput build() {
        return new GitLabSastCiConfigurationInput(global, pipeline, analyzers);
    }
}
