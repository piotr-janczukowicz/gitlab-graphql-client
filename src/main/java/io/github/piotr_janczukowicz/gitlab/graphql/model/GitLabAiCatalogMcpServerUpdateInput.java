package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogMcpServerUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable String description,
        @Nullable String url,
        @Nullable String homepageUrl,
        @Nullable GitLabAiCatalogMcpServerTransport transport,
        @Nullable GitLabAiCatalogMcpServerAuthType authType,
        @Nullable String oauthClientId,
        @Nullable String oauthClientSecret) {
    public GitLabAiCatalogMcpServerUpdateInput {
        requireNonNull(id, "id");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code oauthClientSecret} redacted
     */
    @Override
    public String toString() {
        return "GitLabAiCatalogMcpServerUpdateInput[clientMutationId=" + clientMutationId + ", id=" + id + ", name="
                + name + ", description=" + description + ", url=" + url + ", homepageUrl=" + homepageUrl
                + ", transport=" + transport + ", authType=" + authType + ", oauthClientId=" + oauthClientId
                + ", oauthClientSecret=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("description", description)
                .value("url", url)
                .value("homepageUrl", homepageUrl)
                .value("transport", transport, GitLabAiCatalogMcpServerTransport::value)
                .value("authType", authType, GitLabAiCatalogMcpServerAuthType::value)
                .value("oauthClientId", oauthClientId)
                .value("oauthClientSecret", oauthClientSecret)
                .build();
    }
}
