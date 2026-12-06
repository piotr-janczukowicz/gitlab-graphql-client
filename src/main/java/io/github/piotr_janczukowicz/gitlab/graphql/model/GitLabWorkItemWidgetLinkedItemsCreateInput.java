package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetLinkedItemsCreateInput(
        @Nullable GitLabWorkItemRelatedLinkType linkType, List<String> workItemsIds) {
    public GitLabWorkItemWidgetLinkedItemsCreateInput {
        workItemsIds = ListUtils.copyOf(workItemsIds, "workItemsIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("linkType", linkType, GitLabWorkItemRelatedLinkType::value)
                .value("workItemsIds", workItemsIds)
                .build();
    }
}
