package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemDecisionResolveInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String resolutionRationale,
        @Nullable List<String> selectedOptionIds,
        @Nullable String resolvingNoteId,
        @Nullable String selectedOptionContent) {
    public GitLabWorkItemDecisionResolveInput {
        requireNonNull(id, "id");
        selectedOptionIds = ListUtils.copy(selectedOptionIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("resolutionRationale", resolutionRationale)
                .value("selectedOptionIds", selectedOptionIds)
                .value("resolvingNoteId", resolvingNoteId)
                .value("selectedOptionContent", selectedOptionContent)
                .build();
    }
}
