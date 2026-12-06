package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignAtVersionSelector {

    <R extends @Nullable Object> R design(Function<GitLabDesignSelector, R> selection);

    <R extends @Nullable Object> R diffRefs(Function<GitLabDiffRefsSelector, R> selection);

    GitLabDesignVersionEvent event();

    String filename();

    String fullPath();

    String id();

    String image();

    @Nullable String imageV432x230();

    <R extends @Nullable Object> R issue(Function<GitLabIssueSelector, R> selection);

    int notesCount();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> R version(Function<GitLabDesignVersionSelector, R> selection);
}
