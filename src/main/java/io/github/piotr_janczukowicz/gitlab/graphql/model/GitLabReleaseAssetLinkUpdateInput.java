package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabReleaseAssetLinkUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable String url,
        @Nullable String directAssetPath,
        @Nullable GitLabReleaseAssetLinkType linkType) {
    public GitLabReleaseAssetLinkUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("url", url)
                .value("directAssetPath", directAssetPath)
                .value("linkType", linkType, GitLabReleaseAssetLinkType::value)
                .build();
    }
}
