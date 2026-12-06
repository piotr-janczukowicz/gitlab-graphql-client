package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemDecisionUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String question,
        @Deprecated(since = "19.6") @Nullable String title,
        @Nullable String description,
        @Nullable String resolutionRationale,
        @Nullable String resolvedById,
        @Nullable String resolvingNoteId,
        @Nullable String discussionId,
        @Nullable String sourceLink,
        @Nullable List<GitLabWorkItemDecisionOptionUpdateInput> options,
        @Nullable String selectedOptionContent) {
    public GitLabWorkItemDecisionUpdateInput {
        requireNonNull(id, "id");
        options = ListUtils.copy(options);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("question", question)
                .value("title", title)
                .value("description", description)
                .value("resolutionRationale", resolutionRationale)
                .value("resolvedById", resolvedById)
                .value("resolvingNoteId", resolvingNoteId)
                .value("discussionId", discussionId)
                .value("sourceLink", sourceLink)
                .values("options", options, GitLabWorkItemDecisionOptionUpdateInput::toVariable)
                .value("selectedOptionContent", selectedOptionContent)
                .build();
    }
}
