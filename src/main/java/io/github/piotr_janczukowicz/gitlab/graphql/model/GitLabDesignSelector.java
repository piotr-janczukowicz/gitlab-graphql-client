package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignSelector {

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, GitLabDesignCurrentUserTodosFilter filter, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, Function<GitLabTodoSelector, R> selection);

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> R diffRefs(Function<GitLabDiffRefsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    GitLabDesignVersionEvent event();

    String filename();

    String fullPath();

    String id();

    String image();

    @Nullable String imageV432x230();

    boolean imported();

    GitLabImportSource importedFrom();

    <R extends @Nullable Object> R issue(Function<GitLabIssueSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabDesignNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    int notesCount();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, GitLabDesignVersionsFilter filter, Function<GitLabDesignVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabDesignVersionSelector, R> selection);

    String webUrl();
}
