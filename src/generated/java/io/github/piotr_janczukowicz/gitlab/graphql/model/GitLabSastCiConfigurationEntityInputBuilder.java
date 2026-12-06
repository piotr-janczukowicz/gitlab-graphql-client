package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSastCiConfigurationEntityInputBuilder {

    private String field;
    private String defaultValue;
    private String value;

    private GitLabSastCiConfigurationEntityInputBuilder() {}

    public static GitLabSastCiConfigurationEntityInputBuilder builder() {
        return new GitLabSastCiConfigurationEntityInputBuilder();
    }

    public static GitLabSastCiConfigurationEntityInputBuilder builder(final GitLabSastCiConfigurationEntityInput from) {
        return new GitLabSastCiConfigurationEntityInputBuilder()
                .field(from.field())
                .defaultValue(from.defaultValue())
                .value(from.value());
    }

    public GitLabSastCiConfigurationEntityInputBuilder field(final String field) {
        this.field = field;
        return this;
    }

    public GitLabSastCiConfigurationEntityInputBuilder defaultValue(final String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitLabSastCiConfigurationEntityInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSastCiConfigurationEntityInput build() {
        return new GitLabSastCiConfigurationEntityInput(field, defaultValue, value);
    }
}
