package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabRequirementStatesCountSelector {

    @Nullable Integer archived();

    @Nullable Integer opened();
}
