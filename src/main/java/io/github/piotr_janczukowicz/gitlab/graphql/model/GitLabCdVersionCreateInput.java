package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdVersionCreateInput(@Nullable String clientMutationId, String artifactSourceId, String name) {
    public GitLabCdVersionCreateInput {
        requireNonNull(artifactSourceId, "artifactSourceId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("artifactSourceId", artifactSourceId)
                .value("name", name)
                .build();
    }
}
