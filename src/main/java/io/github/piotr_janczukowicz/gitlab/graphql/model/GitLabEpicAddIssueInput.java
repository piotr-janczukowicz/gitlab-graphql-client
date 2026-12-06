package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabEpicAddIssueInput(
        @Nullable String clientMutationId, String iid, String groupPath, String projectPath, String issueIid) {
    public GitLabEpicAddIssueInput {
        requireNonNull(iid, "iid");
        requireNonNull(groupPath, "groupPath");
        requireNonNull(projectPath, "projectPath");
        requireNonNull(issueIid, "issueIid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("iid", iid)
                .value("groupPath", groupPath)
                .value("projectPath", projectPath)
                .value("issueIid", issueIid)
                .build();
    }
}
