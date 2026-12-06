package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCiBuildNeedSelector {

    String id();

    @Nullable String name();
}
