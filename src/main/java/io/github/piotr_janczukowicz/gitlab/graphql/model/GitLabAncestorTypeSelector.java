package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAncestorTypeSelector {

    @Nullable String name();

    @Nullable String version();
}
