package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAiAdditionalContextSelector {

    GitLabAiAdditionalContextCategory category();

    String content();

    String id();

    @Nullable GitLabJson metadata();
}
