package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiAdditionalContextInputBuilder {

    private String id;
    private GitLabAiAdditionalContextCategory category;
    private String content;
    private GitLabJson metadata;

    private GitLabAiAdditionalContextInputBuilder() {}

    public static GitLabAiAdditionalContextInputBuilder builder() {
        return new GitLabAiAdditionalContextInputBuilder();
    }

    public static GitLabAiAdditionalContextInputBuilder builder(final GitLabAiAdditionalContextInput from) {
        return new GitLabAiAdditionalContextInputBuilder()
                .id(from.id())
                .category(from.category())
                .content(from.content())
                .metadata(from.metadata());
    }

    public GitLabAiAdditionalContextInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiAdditionalContextInputBuilder category(final GitLabAiAdditionalContextCategory category) {
        this.category = category;
        return this;
    }

    public GitLabAiAdditionalContextInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabAiAdditionalContextInputBuilder metadata(final GitLabJson metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitLabAiAdditionalContextInput build() {
        return new GitLabAiAdditionalContextInput(id, category, content, metadata);
    }
}
