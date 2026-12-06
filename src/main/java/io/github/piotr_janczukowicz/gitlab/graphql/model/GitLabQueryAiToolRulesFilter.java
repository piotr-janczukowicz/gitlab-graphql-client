package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAiToolRulesFilter(
        @Nullable String projectPath,
        @Nullable String search,
        @Nullable GitLabAiToolActionType actionType,
        @Experimental @Nullable GitLabAiToolSource source) {}
