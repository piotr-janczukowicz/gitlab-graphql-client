package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabVulnerabilitiesRemoveAllFromProjectInput(
        @Nullable String clientMutationId,
        List<String> projectIds,
        @Nullable Boolean resolvedOnDefaultBranch) {
    public GitLabVulnerabilitiesRemoveAllFromProjectInput {
        projectIds = ListUtils.copyOf(projectIds, "projectIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectIds", projectIds)
                .value("resolvedOnDefaultBranch", resolvedOnDefaultBranch)
                .build();
    }
}
