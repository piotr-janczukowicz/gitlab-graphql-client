package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestResolveConflictsInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Nullable String commitMessage,
        List<GitLabMergeRequestConflictFileResolutionInput> files) {
    public GitLabMergeRequestResolveConflictsInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        files = ListUtils.copyOf(files, "files");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("commitMessage", commitMessage)
                .values("files", files, GitLabMergeRequestConflictFileResolutionInput::toVariable)
                .build();
    }
}
