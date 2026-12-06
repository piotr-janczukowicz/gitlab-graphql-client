package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemDecisionOptionInputBuilder {

    private String content;
    private String description;
    private Boolean recommended;

    private GitLabWorkItemDecisionOptionInputBuilder() {}

    public static GitLabWorkItemDecisionOptionInputBuilder builder() {
        return new GitLabWorkItemDecisionOptionInputBuilder();
    }

    public static GitLabWorkItemDecisionOptionInputBuilder builder(final GitLabWorkItemDecisionOptionInput from) {
        return new GitLabWorkItemDecisionOptionInputBuilder()
                .content(from.content())
                .description(from.description())
                .recommended(from.recommended());
    }

    public GitLabWorkItemDecisionOptionInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWorkItemDecisionOptionInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemDecisionOptionInputBuilder recommended(final Boolean recommended) {
        this.recommended = recommended;
        return this;
    }

    public GitLabWorkItemDecisionOptionInput build() {
        return new GitLabWorkItemDecisionOptionInput(content, description, recommended);
    }
}
