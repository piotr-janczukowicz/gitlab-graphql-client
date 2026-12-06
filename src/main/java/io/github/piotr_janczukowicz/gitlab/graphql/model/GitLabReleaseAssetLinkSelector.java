package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabReleaseAssetLinkSelector {

    @Nullable String directAssetPath();

    @Nullable String directAssetUrl();

    String id();

    @Nullable GitLabReleaseAssetLinkType linkType();

    @Nullable String name();

    @Nullable String url();
}
