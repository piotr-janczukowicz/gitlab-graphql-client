package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabRecentFailuresSelector {

    @Nullable String baseBranch();

    @Nullable Integer count();
}
