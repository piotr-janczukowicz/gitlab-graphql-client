package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCiInstanceVariableSelector {

    @Nullable String description();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.3")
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
