package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSastCiConfigurationAnalyzersEntityInputBuilder {

    private String name;
    private Boolean enabled;
    private List<GitLabSastCiConfigurationEntityInput> variables;

    private GitLabSastCiConfigurationAnalyzersEntityInputBuilder() {}

    public static GitLabSastCiConfigurationAnalyzersEntityInputBuilder builder() {
        return new GitLabSastCiConfigurationAnalyzersEntityInputBuilder();
    }

    public static GitLabSastCiConfigurationAnalyzersEntityInputBuilder builder(final GitLabSastCiConfigurationAnalyzersEntityInput from) {
        return new GitLabSastCiConfigurationAnalyzersEntityInputBuilder()
                .name(from.name())
                .enabled(from.enabled())
                .variables(from.variables());
    }

    public GitLabSastCiConfigurationAnalyzersEntityInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSastCiConfigurationAnalyzersEntityInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabSastCiConfigurationAnalyzersEntityInputBuilder variables(final List<GitLabSastCiConfigurationEntityInput> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabSastCiConfigurationAnalyzersEntityInput build() {
        return new GitLabSastCiConfigurationAnalyzersEntityInput(name, enabled, variables);
    }
}
