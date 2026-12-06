package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabContainerUpstreamUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable String description,
        @Nullable String url,
        @Nullable Integer cacheValidityHours,
        @Nullable String username,
        @Nullable String password) {
    public GitLabContainerUpstreamUpdateInput {
        requireNonNull(id, "id");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabContainerUpstreamUpdateInput[clientMutationId=" + clientMutationId + ", id=" + id + ", name="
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
