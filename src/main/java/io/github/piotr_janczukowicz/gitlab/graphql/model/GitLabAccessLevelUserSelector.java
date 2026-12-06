package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAccessLevelUserSelector {

    @Nullable String avatarUrl();

    String id();

    String name();

    @Nullable String publicEmail();

    String username();

    String webPath();

    String webUrl();
}
