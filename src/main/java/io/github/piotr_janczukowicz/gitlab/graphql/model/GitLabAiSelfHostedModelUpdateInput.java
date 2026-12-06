package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiSelfHostedModelUpdateInput(
        @Nullable String clientMutationId,
        String id,
        String name,
        GitLabAiAcceptedSelfHostedModels model,
        @Nullable String endpoint,
        @Nullable String apiToken,
        @Nullable String identifier,
        @Nullable String iamRole,
        GitLabAiSelfHostedModelProvider provider) {
    public GitLabAiSelfHostedModelUpdateInput {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(model, "model");
        requireNonNull(provider, "provider");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code apiToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabAiSelfHostedModelUpdateInput[clientMutationId=" + clientMutationId + ", id=" + id + ", name="
                + name + ", model=" + model + ", endpoint=" + endpoint + ", apiToken=<redacted>, identifier="
                + identifier + ", iamRole=" + iamRole + ", provider=" + provider + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("model", model, GitLabAiAcceptedSelfHostedModels::value)
                .value("endpoint", endpoint)
                .value("apiToken", apiToken)
                .value("identifier", identifier)
                .value("iamRole", iamRole)
                .value("provider", provider, GitLabAiSelfHostedModelProvider::value)
                .build();
    }
}
