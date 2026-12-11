package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWikiPageSelector {

    <R extends @Nullable Object> Connection<R> awardEmoji(
            Paging paging, Function<GitLabAwardEmojiSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable String content();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lastVersion(Function<GitLabWikiPageVersionSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabWikiPageNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    @Nullable String slug();

    boolean subscribed();

    String title();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int userNotesCount();

    <R extends @Nullable Object> R userPermissions(Function<GitLabWikiPagePermissionsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabWikiPageVersionSelector, R> selection);

    @Nullable String webUrl();
}
