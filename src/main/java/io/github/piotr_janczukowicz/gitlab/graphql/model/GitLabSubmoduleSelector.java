package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabSubmoduleSelector {

    String flatPath();

    String id();

    String name();

    String path();

    String sha();

    @Nullable String treeUrl();

    GitLabEntryType type();

    @Nullable String webUrl();
}
