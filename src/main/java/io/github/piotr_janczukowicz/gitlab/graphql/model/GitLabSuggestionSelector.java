package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabSuggestionSelector {

    boolean applied();

    String fromContent();

    int fromLine();

    String id();

    String toContent();

    int toLine();
}
