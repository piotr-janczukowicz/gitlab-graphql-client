package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabClusterAgentUrlConfigurationCreateInput(
        @Nullable String clientMutationId,
        String clusterAgentId,
        String url,
        @Nullable String clientCert,
        @Nullable String clientKey,
        @Nullable String caCert,
        @Nullable String tlsHost) {
    public GitLabClusterAgentUrlConfigurationCreateInput {
        requireNonNull(clusterAgentId, "clusterAgentId");
        requireNonNull(url, "url");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code clientKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabClusterAgentUrlConfigurationCreateInput[clientMutationId=" + clientMutationId
                + ", clusterAgentId=" + clusterAgentId + ", url=" + url + ", clientCert=" + clientCert
                + ", clientKey=<redacted>, caCert=" + caCert + ", tlsHost=" + tlsHost + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("clusterAgentId", clusterAgentId)
                .value("url", url)
                .value("clientCert", clientCert)
                .value("clientKey", clientKey)
                .value("caCert", caCert)
                .value("tlsHost", tlsHost)
                .build();
    }
}
