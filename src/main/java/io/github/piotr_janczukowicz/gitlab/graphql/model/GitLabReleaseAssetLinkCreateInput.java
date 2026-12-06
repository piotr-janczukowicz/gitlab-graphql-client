package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabReleaseAssetLinkCreateInput(
        @Nullable String clientMutationId,
        String name,
        String url,
        @Nullable String directAssetPath,
        @Nullable GitLabReleaseAssetLinkType linkType,
        String projectPath,
        String tagName) {
    public GitLabReleaseAssetLinkCreateInput {
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireNonNull(projectPath, "projectPath");
        requireNonNull(tagName, "tagName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("url", url)
                .value("directAssetPath", directAssetPath)
                .value("linkType", linkType, GitLabReleaseAssetLinkType::value)
                .value("projectPath", projectPath)
                .value("tagName", tagName)
                .build();
    }
}
