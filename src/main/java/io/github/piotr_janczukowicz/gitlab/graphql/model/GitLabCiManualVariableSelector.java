package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCiManualVariableSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.3")
    @Nullable String environmentScope();

    String id();

    @Nullable String key();

    @Nullable Boolean raw();

    @Nullable String value();

    @Nullable GitLabCiVariableType variableType();
}
