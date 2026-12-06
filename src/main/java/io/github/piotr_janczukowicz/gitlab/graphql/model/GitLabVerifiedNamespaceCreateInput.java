package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabVerifiedNamespaceCreateInput(
        @Nullable String clientMutationId,
        String namespacePath,
        GitLabCiCatalogResourceVerificationLevel verificationLevel) {
    public GitLabVerifiedNamespaceCreateInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(verificationLevel, "verificationLevel");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("verificationLevel", verificationLevel, GitLabCiCatalogResourceVerificationLevel::value)
                .build();
    }
}
