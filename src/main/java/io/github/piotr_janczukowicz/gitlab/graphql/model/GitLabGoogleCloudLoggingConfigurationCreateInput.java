package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabGoogleCloudLoggingConfigurationCreateInput(
        @Nullable String clientMutationId,
        @Nullable String name,
        String groupPath,
        String googleProjectIdName,
        String clientEmail,
        @Nullable String logIdName,
        String privateKey) {
    public GitLabGoogleCloudLoggingConfigurationCreateInput {
        requireNonNull(groupPath, "groupPath");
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
        return "GitLabGoogleCloudLoggingConfigurationCreateInput[clientMutationId=" + clientMutationId + ", name="
                + name + ", groupPath=" + groupPath + ", googleProjectIdName=" + googleProjectIdName + ", clientEmail="
                + clientEmail + ", logIdName=" + logIdName + ", privateKey=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("groupPath", groupPath)
                .value("googleProjectIdName", googleProjectIdName)
                .value("clientEmail", clientEmail)
                .value("logIdName", logIdName)
                .value("privateKey", privateKey)
                .build();
    }
}
