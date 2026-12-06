package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdApplicationFlowDefinitionCreateInput(
        @Nullable String clientMutationId, String applicationId, String definition) {
    public GitLabCdApplicationFlowDefinitionCreateInput {
        requireNonNull(applicationId, "applicationId");
        requireNonNull(definition, "definition");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("applicationId", applicationId)
                .value("definition", definition)
                .build();
    }
}
