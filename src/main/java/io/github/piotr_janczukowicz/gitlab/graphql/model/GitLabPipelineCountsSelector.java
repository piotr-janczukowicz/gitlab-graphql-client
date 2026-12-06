package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPipelineCountsSelector {

    @Nullable Integer all();

    @Nullable Integer finished();

    @Nullable Integer pending();

    @Nullable Integer running();
}
