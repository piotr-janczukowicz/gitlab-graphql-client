package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAscpScanCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String commitSha,
        @Nullable GitLabAscpScanType scanType,
        @Nullable String baseScanId,
        @Nullable String baseCommitSha) {
    public GitLabAscpScanCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(commitSha, "commitSha");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("commitSha", commitSha)
                .value("scanType", scanType, GitLabAscpScanType::value)
                .value("baseScanId", baseScanId)
                .value("baseCommitSha", baseCommitSha)
                .build();
    }
}
