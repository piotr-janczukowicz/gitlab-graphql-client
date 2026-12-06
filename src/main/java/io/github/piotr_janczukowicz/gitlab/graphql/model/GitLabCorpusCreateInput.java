package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCorpusCreateInput(@Nullable String clientMutationId, String packageId, String fullPath) {
    public GitLabCorpusCreateInput {
        requireNonNull(packageId, "packageId");
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("packageId", packageId)
                .value("fullPath", fullPath)
                .build();
    }
}
