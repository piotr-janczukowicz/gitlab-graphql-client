package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabQueryComplexitySelector {

    @Nullable Integer limit();

    @Nullable Integer score();
}
