package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabExternalAuditEventDestinationCreateInput(
        @Nullable String clientMutationId,
        String destinationUrl,
        @Nullable String name,
        String groupPath,
        @Nullable String verificationToken) {
    public GitLabExternalAuditEventDestinationCreateInput {
        requireNonNull(destinationUrl, "destinationUrl");
        requireNonNull(groupPath, "groupPath");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code verificationToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabExternalAuditEventDestinationCreateInput[clientMutationId=" + clientMutationId
                + ", destinationUrl=" + destinationUrl + ", name=" + name + ", groupPath=" + groupPath
                + ", verificationToken=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("destinationUrl", destinationUrl)
                .value("name", name)
                .value("groupPath", groupPath)
                .value("verificationToken", verificationToken)
                .build();
    }
}
