package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabContainerUpstreamTestInput(
        @Nullable String clientMutationId,
        @Nullable String groupPath,
        @Nullable String url,
        @Nullable String username,
        @Nullable String password,
        @Nullable String id) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabContainerUpstreamTestInput[clientMutationId=" + clientMutationId + ", groupPath=" + groupPath
                + ", url=" + url + ", username=" + username + ", password=<redacted>, id=" + id + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("url", url)
                .value("username", username)
                .value("password", password)
                .value("id", id)
                .build();
    }
}
