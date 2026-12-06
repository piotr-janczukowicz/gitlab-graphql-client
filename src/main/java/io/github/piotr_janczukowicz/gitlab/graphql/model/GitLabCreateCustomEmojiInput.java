package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateCustomEmojiInput(
        @Nullable String clientMutationId, String groupPath, String name, String url) {
    public GitLabCreateCustomEmojiInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("name", name)
                .value("url", url)
                .build();
    }
}
