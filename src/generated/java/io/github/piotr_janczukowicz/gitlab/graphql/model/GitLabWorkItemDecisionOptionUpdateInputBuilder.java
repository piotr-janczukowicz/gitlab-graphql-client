package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemDecisionOptionUpdateInputBuilder {

    private String id;
    private String content;
    private String description;
    private Boolean selected;

    private GitLabWorkItemDecisionOptionUpdateInputBuilder() {}

    public static GitLabWorkItemDecisionOptionUpdateInputBuilder builder() {
        return new GitLabWorkItemDecisionOptionUpdateInputBuilder();
    }

    public static GitLabWorkItemDecisionOptionUpdateInputBuilder builder(final GitLabWorkItemDecisionOptionUpdateInput from) {
        return new GitLabWorkItemDecisionOptionUpdateInputBuilder()
                .id(from.id())
                .content(from.content())
                .description(from.description())
                .selected(from.selected());
    }

    public GitLabWorkItemDecisionOptionUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemDecisionOptionUpdateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWorkItemDecisionOptionUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemDecisionOptionUpdateInputBuilder selected(final Boolean selected) {
        this.selected = selected;
        return this;
    }

    public GitLabWorkItemDecisionOptionUpdateInput build() {
        return new GitLabWorkItemDecisionOptionUpdateInput(id, content, description, selected);
    }
}
