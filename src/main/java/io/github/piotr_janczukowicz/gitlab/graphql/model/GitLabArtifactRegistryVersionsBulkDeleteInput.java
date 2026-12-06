package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryVersionsBulkDeleteInput(
        @Nullable String clientMutationId, String name, String packageId, List<String> ids) {
    public GitLabArtifactRegistryVersionsBulkDeleteInput {
        requireNonNull(name, "name");
        requireNonNull(packageId, "packageId");
        ids = ListUtils.copyOf(ids, "ids");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("packageId", packageId)
                .value("ids", ids)
                .build();
    }
}
