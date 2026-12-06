package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPipelineManualVariableSelector {

    String id();

    @Nullable String key();

    @Nullable String value();
}
