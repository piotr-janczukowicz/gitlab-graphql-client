package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabReleaseAssetLinkInput(
        String name,
        String url,
        @Nullable String directAssetPath,
        @Nullable GitLabReleaseAssetLinkType linkType) {
    public GitLabReleaseAssetLinkInput {
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("url", url)
                .value("directAssetPath", directAssetPath)
                .value("linkType", linkType, GitLabReleaseAssetLinkType::value)
                .build();
    }
}
