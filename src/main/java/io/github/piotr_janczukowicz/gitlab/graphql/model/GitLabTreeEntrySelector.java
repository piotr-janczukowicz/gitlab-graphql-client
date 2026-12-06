package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabTreeEntrySelector {

    String flatPath();

    String id();

    String name();

    String path();

    String sha();

    GitLabEntryType type();

    @Nullable String webPath();

    @Nullable String webUrl();
}
