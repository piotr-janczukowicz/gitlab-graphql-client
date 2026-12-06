package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabBoardEpicSelector {

    <R extends @Nullable Object> Connection<R> ancestors(
            Paging paging, GitLabBoardEpicAncestorsFilter filter, Function<GitLabEpicSelector, R> selection);

    <R extends @Nullable Object> Connection<R> ancestors(Paging paging, Function<GitLabEpicSelector, R> selection);

    <R extends @Nullable Object> R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> Connection<R> awardEmoji(
            Paging paging, Function<GitLabAwardEmojiSelector, R> selection);

    @Nullable Boolean blocked();

    @Nullable Integer blockedByCount();

    <R extends @Nullable Object> Connection<R> blockedByEpics(Paging paging, Function<GitLabEpicSelector, R> selection);

    @Nullable Integer blockingCount();

    <R extends @Nullable Object> Connection<R> children(
            Paging paging, GitLabBoardEpicChildrenFilter filter, Function<GitLabEpicSelector, R> selection);

    <R extends @Nullable Object> Connection<R> children(Paging paging, Function<GitLabEpicSelector, R> selection);

    @Nullable Instant closedAt();

    @Nullable String color();

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable Boolean confidential();

    @Nullable Instant createdAt();

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, GitLabBoardEpicCurrentUserTodosFilter filter, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> Connection<R> currentUserTodos(
            Paging paging, Function<GitLabTodoSelector, R> selection);

    <R extends @Nullable Object> @Nullable R defaultProjectForIssueCreation(
            Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R descendantCounts(Function<GitLabEpicDescendantCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R descendantWeightSum(
            Function<GitLabEpicDescendantWeightsSelector, R> selection);

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    int downvotes();

    @Nullable Instant dueDate();

    @Nullable Instant dueDateFixed();

    @Nullable Instant dueDateFromInheritedSource();

    @Nullable Instant dueDateFromMilestones();

    @Nullable Boolean dueDateIsFixed();

    <R extends @Nullable Object> Connection<R> events(Paging paging, Function<GitLabEventSelector, R> selection);

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    boolean hasChildren();

    boolean hasChildrenWithinTimeframe();

    boolean hasIssues();

    boolean hasParent();

    <R extends @Nullable Object> @Nullable R healthStatus(Function<GitLabEpicHealthStatusSelector, R> selection);

    String id();

    String iid();

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitLabEpicIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> linkedWorkItems(
            Paging paging,
            GitLabBoardEpicLinkedWorkItemsFilter filter,
            Function<GitLabLinkedWorkItemTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> linkedWorkItems(
            Paging paging, Function<GitLabLinkedWorkItemTypeSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabBoardEpicNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> @Nullable R parent(Function<GitLabEpicSelector, R> selection);

    <R extends @Nullable Object> Connection<R> participants(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);

    String reference(GitLabBoardEpicReferenceFilter filter);

    String reference();

    @Nullable String relationPath();

    @Nullable Integer relativePosition();

    @Nullable Instant startDate();

    @Nullable Instant startDateFixed();

    @Nullable Instant startDateFromInheritedSource();

    @Nullable Instant startDateFromMilestones();

    @Nullable Boolean startDateIsFixed();

    GitLabEpicState state();

    boolean subscribed();

    @Nullable String textColor();

    @Nullable String title();

    @Nullable String titleHtml();

    @Nullable Instant updatedAt();

    int upvotes();

    int userDiscussionsCount();

    int userNotesCount();

    <R extends @Nullable Object> R userPermissions(Function<GitLabEpicPermissionsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R userPreferences(
            Function<GitLabBoardEpicUserPreferencesSelector, R> selection);

    String webPath();

    String webUrl();

    String workItemId();
}
