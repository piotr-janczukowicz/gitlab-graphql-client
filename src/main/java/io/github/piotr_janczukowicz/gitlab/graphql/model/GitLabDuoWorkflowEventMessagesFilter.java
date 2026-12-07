package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabDuoWorkflowEventMessagesFilter(
        @Experimental @Nullable Boolean includePendingRequests,
        @Experimental @Nullable List<GitLabDuoMessageKind> kinds,
        @Experimental @Nullable String search) {
    public GitLabDuoWorkflowEventMessagesFilter {
        kinds = ListUtils.copy(kinds);
    }
}
