package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCiProjectVariableSelector {

    @Nullable String description();

    @Nullable String environmentScope();

    @Nullable Boolean hidden();

    String id();

    @Nullable String key();

    @Nullable Boolean masked();

    @Nullable Boolean isProtected();

    @Nullable Boolean raw();

    @Nullable String value();

    @Nullable GitLabCiVariableType variableType();
}
