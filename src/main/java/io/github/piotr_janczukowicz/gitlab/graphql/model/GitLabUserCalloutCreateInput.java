package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserCalloutCreateInput(@Nullable String clientMutationId, String featureName) {
    public GitLabUserCalloutCreateInput {
        requireNonNull(featureName, "featureName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("featureName", featureName)
                .build();
    }
}
