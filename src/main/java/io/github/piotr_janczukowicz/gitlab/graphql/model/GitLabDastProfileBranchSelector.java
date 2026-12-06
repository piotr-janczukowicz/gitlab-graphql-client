package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDastProfileBranchSelector {

    @Nullable Boolean exists();

    @Nullable String name();
}
