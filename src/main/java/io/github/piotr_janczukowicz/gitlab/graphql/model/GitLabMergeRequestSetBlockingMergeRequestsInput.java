package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestSetBlockingMergeRequestsInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> blockingMergeRequestReferences) {
    public GitLabMergeRequestSetBlockingMergeRequestsInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        blockingMergeRequestReferences =
                ListUtils.copyOf(blockingMergeRequestReferences, "blockingMergeRequestReferences");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("blockingMergeRequestReferences", blockingMergeRequestReferences)
                .build();
    }
}
