package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogItemConsumerVariableInputBuilder {

    private Boolean destroy;
    private String id;
    private String key;
    private Boolean masked;
    private String value;

    private GitLabAiCatalogItemConsumerVariableInputBuilder() {}

    public static GitLabAiCatalogItemConsumerVariableInputBuilder builder() {
        return new GitLabAiCatalogItemConsumerVariableInputBuilder();
    }

    public static GitLabAiCatalogItemConsumerVariableInputBuilder builder(final GitLabAiCatalogItemConsumerVariableInput from) {
        return new GitLabAiCatalogItemConsumerVariableInputBuilder()
                .destroy(from.destroy())
                .id(from.id())
                .key(from.key())
                .masked(from.masked())
                .value(from.value());
    }

    public GitLabAiCatalogItemConsumerVariableInputBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabAiCatalogItemConsumerVariableInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogItemConsumerVariableInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabAiCatalogItemConsumerVariableInputBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabAiCatalogItemConsumerVariableInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabAiCatalogItemConsumerVariableInput build() {
        return new GitLabAiCatalogItemConsumerVariableInput(destroy, id, key, masked, value);
    }
}
