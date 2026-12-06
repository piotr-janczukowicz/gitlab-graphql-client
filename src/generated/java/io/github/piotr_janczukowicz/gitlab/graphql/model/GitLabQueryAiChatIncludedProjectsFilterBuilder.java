package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiChatIncludedProjectsFilterBuilder {

    private String search;

    private GitLabQueryAiChatIncludedProjectsFilterBuilder() {}

    public static GitLabQueryAiChatIncludedProjectsFilterBuilder builder() {
        return new GitLabQueryAiChatIncludedProjectsFilterBuilder();
    }

    public static GitLabQueryAiChatIncludedProjectsFilterBuilder builder(final GitLabQueryAiChatIncludedProjectsFilter from) {
        return new GitLabQueryAiChatIncludedProjectsFilterBuilder()
                .search(from.search());
    }

    public GitLabQueryAiChatIncludedProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAiChatIncludedProjectsFilter build() {
        return new GitLabQueryAiChatIncludedProjectsFilter(search);
    }
}
