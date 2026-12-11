package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCiVariablesSecretsMigrationRetryDuoSessionInput(
        @Nullable String clientMutationId, String projectPath, String sessionId) {
    public GitLabCiVariablesSecretsMigrationRetryDuoSessionInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(sessionId, "sessionId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("sessionId", sessionId)
                .build();
    }
}
