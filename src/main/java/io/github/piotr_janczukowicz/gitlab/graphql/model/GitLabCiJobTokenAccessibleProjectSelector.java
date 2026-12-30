package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCiJobTokenAccessibleProjectSelector {

    @Nullable String avatarUrl();

    String fullPath();

    String id();

    String name();

    String path();

    @Nullable String webPath();

    @Nullable String webUrl();
}
