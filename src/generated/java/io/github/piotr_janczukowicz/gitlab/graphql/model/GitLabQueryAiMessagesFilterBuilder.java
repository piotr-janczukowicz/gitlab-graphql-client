package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryAiMessagesFilterBuilder {

    private List<String> requestIds;
    private List<GitLabAiMessageRole> roles;
    private GitLabAiConversationsThreadsConversationType conversationType;
    private String threadId;

    private GitLabQueryAiMessagesFilterBuilder() {}

    public static GitLabQueryAiMessagesFilterBuilder builder() {
        return new GitLabQueryAiMessagesFilterBuilder();
    }

    public static GitLabQueryAiMessagesFilterBuilder builder(final GitLabQueryAiMessagesFilter from) {
        return new GitLabQueryAiMessagesFilterBuilder()
                .requestIds(from.requestIds())
                .roles(from.roles())
                .conversationType(from.conversationType())
                .threadId(from.threadId());
    }

    public GitLabQueryAiMessagesFilterBuilder requestIds(final List<String> requestIds) {
        this.requestIds = requestIds;
        return this;
    }

    public GitLabQueryAiMessagesFilterBuilder roles(final List<GitLabAiMessageRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitLabQueryAiMessagesFilterBuilder conversationType(final GitLabAiConversationsThreadsConversationType conversationType) {
        this.conversationType = conversationType;
        return this;
    }

    public GitLabQueryAiMessagesFilterBuilder threadId(final String threadId) {
        this.threadId = threadId;
        return this;
    }

    public GitLabQueryAiMessagesFilter build() {
        return new GitLabQueryAiMessagesFilter(requestIds, roles, conversationType, threadId);
    }
}
