package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBulkDestroyJobArtifactsInput(
        @Nullable String clientMutationId, List<String> ids, String projectId) {
    public GitLabBulkDestroyJobArtifactsInput {
        ids = ListUtils.copyOf(ids, "ids");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ids", ids)
                .value("projectId", projectId)
                .build();
    }
}
