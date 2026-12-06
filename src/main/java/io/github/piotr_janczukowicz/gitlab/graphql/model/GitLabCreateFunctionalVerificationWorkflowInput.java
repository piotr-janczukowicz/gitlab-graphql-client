package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateFunctionalVerificationWorkflowInput(
        @Nullable String clientMutationId, GitLabFunctionalVerificationCheckType checkType, String fullPath) {
    public GitLabCreateFunctionalVerificationWorkflowInput {
        requireNonNull(checkType, "checkType");
        requireNonNull(fullPath, "fullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("checkType", checkType, GitLabFunctionalVerificationCheckType::value)
                .value("fullPath", fullPath)
                .build();
    }
}
