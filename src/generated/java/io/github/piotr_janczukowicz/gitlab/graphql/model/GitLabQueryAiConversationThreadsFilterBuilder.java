package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiConversationThreadsFilterBuilder {

    private GitLabAiConversationsThreadsConversationType conversationType;
    private String id;

    private GitLabQueryAiConversationThreadsFilterBuilder() {}

    public static GitLabQueryAiConversationThreadsFilterBuilder builder() {
        return new GitLabQueryAiConversationThreadsFilterBuilder();
    }

    public static GitLabQueryAiConversationThreadsFilterBuilder builder(final GitLabQueryAiConversationThreadsFilter from) {
        return new GitLabQueryAiConversationThreadsFilterBuilder()
                .conversationType(from.conversationType())
                .id(from.id());
    }

    public GitLabQueryAiConversationThreadsFilterBuilder conversationType(final GitLabAiConversationsThreadsConversationType conversationType) {
        this.conversationType = conversationType;
        return this;
    }

    public GitLabQueryAiConversationThreadsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryAiConversationThreadsFilter build() {
        return new GitLabQueryAiConversationThreadsFilter(conversationType, id);
    }
}
