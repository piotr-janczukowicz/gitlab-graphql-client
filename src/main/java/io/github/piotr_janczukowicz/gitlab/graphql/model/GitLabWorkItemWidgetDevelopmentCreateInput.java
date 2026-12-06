package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetDevelopmentCreateInput(
        @Nullable GitLabMergeRequestWorkItemLinkType linkType, List<String> mergeRequestIds) {
    public GitLabWorkItemWidgetDevelopmentCreateInput {
        mergeRequestIds = ListUtils.copyOf(mergeRequestIds, "mergeRequestIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("linkType", linkType, GitLabMergeRequestWorkItemLinkType::value)
                .value("mergeRequestIds", mergeRequestIds)
                .build();
    }
}
