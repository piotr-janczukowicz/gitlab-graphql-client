package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabEpicBoardCreateInput(
        @Nullable String clientMutationId,
        @Nullable Boolean displayColors,
        @Nullable String name,
        @Nullable Boolean hideBacklogList,
        @Nullable Boolean hideClosedList,
        @Nullable List<String> labels,
        @Nullable List<String> labelIds,
        @Nullable String groupPath) {
    public GitLabEpicBoardCreateInput {
        labels = ListUtils.copy(labels);
        labelIds = ListUtils.copy(labelIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("displayColors", displayColors)
                .value("name", name)
                .value("hideBacklogList", hideBacklogList)
                .value("hideClosedList", hideClosedList)
                .value("labels", labels)
                .value("labelIds", labelIds)
                .value("groupPath", groupPath)
                .build();
    }
}
