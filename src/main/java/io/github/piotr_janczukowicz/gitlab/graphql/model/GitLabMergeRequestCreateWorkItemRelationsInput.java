package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestCreateWorkItemRelationsInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> workItemIds,
        @Nullable GitLabMergeRequestWorkItemLinkType linkType) {
    public GitLabMergeRequestCreateWorkItemRelationsInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        workItemIds = ListUtils.copyOf(workItemIds, "workItemIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("workItemIds", workItemIds)
                .value("linkType", linkType, GitLabMergeRequestWorkItemLinkType::value)
                .build();
    }
}
