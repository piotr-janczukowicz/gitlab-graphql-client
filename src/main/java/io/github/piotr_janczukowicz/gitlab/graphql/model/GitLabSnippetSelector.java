package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSnippetSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> blobs(
            Paging paging, GitLabSnippetBlobsFilter filter, Function<GitLabSnippetBlobSelector, R> selection);

    <R extends @Nullable Object> Connection<R> blobs(Paging paging, Function<GitLabSnippetBlobSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    @Nullable String fileName();

    boolean hidden();

    @Nullable String httpUrlToRepo();

    String id();

    boolean imported();

    GitLabImportSource importedFrom();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabSnippetNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    String rawUrl();

    @Nullable String sshUrlToRepo();

    String title();

    @Nullable String titleHtml();

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabSnippetPermissionsSelector, R> selection);

    GitLabVisibilityLevelsEnum visibilityLevel();

    String webUrl();
}
