package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnthropicComplianceIntegrationCreateInput(
        @Nullable String clientMutationId, String groupPath, String apiKey) {
    public GitLabAnthropicComplianceIntegrationCreateInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(apiKey, "apiKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code apiKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabAnthropicComplianceIntegrationCreateInput[clientMutationId=" + clientMutationId + ", groupPath="
                + groupPath + ", apiKey=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("apiKey", apiKey)
                .build();
    }
}
