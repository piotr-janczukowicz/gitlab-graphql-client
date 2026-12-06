package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemAddLinkedItemsInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable GitLabWorkItemRelatedLinkType linkType,
        List<String> workItemsIds) {
    public GitLabWorkItemAddLinkedItemsInput {
        requireNonNull(id, "id");
        workItemsIds = ListUtils.copyOf(workItemsIds, "workItemsIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("linkType", linkType, GitLabWorkItemRelatedLinkType::value)
                .value("workItemsIds", workItemsIds)
                .build();
    }
}
