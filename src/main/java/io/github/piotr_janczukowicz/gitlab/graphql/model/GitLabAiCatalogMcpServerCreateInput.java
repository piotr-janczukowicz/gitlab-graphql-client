package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogMcpServerCreateInput(
        @Nullable String clientMutationId,
        String name,
        @Nullable String description,
        String url,
        @Nullable String homepageUrl,
        GitLabAiCatalogMcpServerTransport transport,
        GitLabAiCatalogMcpServerAuthType authType,
        @Nullable String oauthClientId,
        @Nullable String oauthClientSecret) {
    public GitLabAiCatalogMcpServerCreateInput {
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireNonNull(transport, "transport");
        requireNonNull(authType, "authType");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code oauthClientSecret} redacted
     */
    @Override
    public String toString() {
        return "GitLabAiCatalogMcpServerCreateInput[clientMutationId=" + clientMutationId + ", name=" + name
                + ", description=" + description + ", url=" + url + ", homepageUrl=" + homepageUrl + ", transport="
                + transport + ", authType=" + authType + ", oauthClientId=" + oauthClientId
                + ", oauthClientSecret=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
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
