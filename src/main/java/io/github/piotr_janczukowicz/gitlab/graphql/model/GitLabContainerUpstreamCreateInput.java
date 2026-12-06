package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabContainerUpstreamCreateInput(
        @Nullable String clientMutationId,
        String id,
        String name,
        @Nullable String description,
        String url,
        @Nullable Integer cacheValidityHours,
        @Nullable String username,
        @Nullable String password) {
    public GitLabContainerUpstreamCreateInput {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabContainerUpstreamCreateInput[clientMutationId=" + clientMutationId + ", id=" + id + ", name="
                + name + ", description=" + description + ", url=" + url + ", cacheValidityHours=" + cacheValidityHours
                + ", username=" + username + ", password=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("description", description)
                .value("url", url)
                .value("cacheValidityHours", cacheValidityHours)
                .value("username", username)
                .value("password", password)
                .build();
    }
}
