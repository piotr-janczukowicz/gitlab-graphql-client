package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdServiceCreateInput(
        @Nullable String clientMutationId,
        String applicationId,
        String name,
        @Nullable String description) {
    public GitLabCdServiceCreateInput {
        requireNonNull(applicationId, "applicationId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("applicationId", applicationId)
                .value("name", name)
                .value("description", description)
                .build();
    }
}
