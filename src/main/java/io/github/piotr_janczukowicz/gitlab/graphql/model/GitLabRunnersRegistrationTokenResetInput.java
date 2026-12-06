package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabRunnersRegistrationTokenResetInput(
        @Nullable String clientMutationId,
        GitLabCiRunnerType type,
        @Nullable String id) {
    public GitLabRunnersRegistrationTokenResetInput {
        requireNonNull(type, "type");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("type", type, GitLabCiRunnerType::value)
                .value("id", id)
                .build();
    }
}
