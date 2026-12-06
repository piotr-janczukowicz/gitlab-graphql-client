package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdArtifactSourceCreateInput(
        @Nullable String clientMutationId,
        String serviceId,
        String name,
        String sourceRef,
        @Nullable GitLabJson sourceConfig) {
    public GitLabCdArtifactSourceCreateInput {
        requireNonNull(serviceId, "serviceId");
        requireNonNull(name, "name");
        requireNonNull(sourceRef, "sourceRef");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("serviceId", serviceId)
                .value("name", name)
                .value("sourceRef", sourceRef)
                .value("sourceConfig", sourceConfig)
                .build();
    }
}
