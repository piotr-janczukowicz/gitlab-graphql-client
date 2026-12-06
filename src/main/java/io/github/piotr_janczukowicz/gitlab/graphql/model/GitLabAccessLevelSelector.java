package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAccessLevelSelector {

    @Nullable String humanAccess();

    @Nullable Integer integerValue();

    @Nullable GitLabAccessLevelEnum stringValue();
}
