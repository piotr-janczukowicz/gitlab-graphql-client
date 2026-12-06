package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPipelineScheduleVariableSelector {

    String id();

    @Nullable String key();

    @Nullable Boolean raw();

    @Nullable String value();

    @Nullable GitLabCiVariableType variableType();
}
