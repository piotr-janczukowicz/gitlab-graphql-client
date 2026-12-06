package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabInstanceGoogleCloudLoggingConfigurationCreateInput(
        @Nullable String clientMutationId,
        @Nullable String name,
        String googleProjectIdName,
        String clientEmail,
        @Nullable String logIdName,
        String privateKey) {
    public GitLabInstanceGoogleCloudLoggingConfigurationCreateInput {
        requireNonNull(googleProjectIdName, "googleProjectIdName");
        requireNonNull(clientEmail, "clientEmail");
        requireNonNull(privateKey, "privateKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code privateKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceGoogleCloudLoggingConfigurationCreateInput[clientMutationId=" + clientMutationId
                + ", name=" + name + ", googleProjectIdName=" + googleProjectIdName + ", clientEmail=" + clientEmail
                + ", logIdName=" + logIdName + ", privateKey=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("googleProjectIdName", googleProjectIdName)
                .value("clientEmail", clientEmail)
                .value("logIdName", logIdName)
                .value("privateKey", privateKey)
                .build();
    }
}
