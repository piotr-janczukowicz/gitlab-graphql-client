package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAiMessagesFilter(
        @Nullable List<String> requestIds,
        @Nullable List<GitLabAiMessageRole> roles,
        @Nullable GitLabAiConversationsThreadsConversationType conversationType,
        @Nullable String threadId) {
    public GitLabQueryAiMessagesFilter {
        requestIds = ListUtils.copy(requestIds);
        roles = ListUtils.copy(roles);
    }
}
