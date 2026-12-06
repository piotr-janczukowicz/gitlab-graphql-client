package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String name,
        @Nullable String googleProjectIdName,
        @Nullable String clientEmail,
        @Nullable String logIdName,
        @Nullable String privateKey,
        @Nullable Boolean active,
        String id) {
    public GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput {
        requireNonNull(id, "id");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code privateKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput[clientMutationId=" + clientMutationId
                + ", name=" + name + ", googleProjectIdName=" + googleProjectIdName + ", clientEmail=" + clientEmail
                + ", logIdName=" + logIdName + ", privateKey=<redacted>, active=" + active + ", id=" + id + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("googleProjectIdName", googleProjectIdName)
                .value("clientEmail", clientEmail)
                .value("logIdName", logIdName)
                .value("privateKey", privateKey)
                .value("active", active)
                .value("id", id)
                .build();
    }
}
