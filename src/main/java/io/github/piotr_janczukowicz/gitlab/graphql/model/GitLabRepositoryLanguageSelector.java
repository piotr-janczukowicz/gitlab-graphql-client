package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabRepositoryLanguageSelector {

    @Nullable String color();

    String name();

    @Nullable Double share();
}
