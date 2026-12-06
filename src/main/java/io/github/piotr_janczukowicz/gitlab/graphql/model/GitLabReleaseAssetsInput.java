package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabReleaseAssetsInput(@Nullable List<GitLabReleaseAssetLinkInput> links) {
    public GitLabReleaseAssetsInput {
        links = ListUtils.copy(links);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("links", links, GitLabReleaseAssetLinkInput::toVariable)
                .build();
    }
}
