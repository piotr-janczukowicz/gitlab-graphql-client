package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemDecisionCreateInput(
        @Nullable String clientMutationId,
        String workItemId,
        @Nullable String question,
        @Deprecated(since = "19.6") @Nullable String title,
        @Nullable String description,
        @Nullable String discussionId,
        @Nullable String sourceLink,
        @Nullable GitLabWorkItemDecisionResolutionInput resolution,
        @Nullable List<GitLabWorkItemDecisionOptionInput> options) {
    public GitLabWorkItemDecisionCreateInput {
        requireNonNull(workItemId, "workItemId");
        options = ListUtils.copy(options);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("workItemId", workItemId)
                .value("question", question)
                .value("title", title)
                .value("description", description)
                .value("discussionId", discussionId)
                .value("sourceLink", sourceLink)
                .value("resolution", resolution, GitLabWorkItemDecisionResolutionInput::toVariable)
                .values("options", options, GitLabWorkItemDecisionOptionInput::toVariable)
                .build();
    }
}
