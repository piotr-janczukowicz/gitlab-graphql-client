package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserSetNamespaceCommitEmailInput(
        @Nullable String clientMutationId,
        String namespaceId,
        @Nullable String emailId) {
    public GitLabUserSetNamespaceCommitEmailInput {
        requireNonNull(namespaceId, "namespaceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespaceId", namespaceId)
                .value("emailId", emailId)
                .build();
    }
}
