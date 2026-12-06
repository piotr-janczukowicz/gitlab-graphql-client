package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabTaskCompletionStatusSelector {

    int completedCount();

    int count();
}
