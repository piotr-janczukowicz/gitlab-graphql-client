package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAgentVersionWarningSelector {

    @Nullable String message();

    @Nullable String type();
}
