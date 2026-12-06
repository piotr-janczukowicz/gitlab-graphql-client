package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabRunnerSetupSelector {

    String installInstructions();

    @Nullable String registerInstructions();
}
