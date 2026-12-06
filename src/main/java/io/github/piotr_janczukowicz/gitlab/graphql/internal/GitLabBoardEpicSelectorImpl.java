package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicAncestorsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicAncestorsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicChildrenFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicChildrenFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicCurrentUserTodosFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicCurrentUserTodosFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicLinkedWorkItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicLinkedWorkItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicReferenceFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicUserPreferencesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicDescendantCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicDescendantWeightsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicHealthStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSearchableField;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLinkedWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedEpicFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeframe;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnionedEpicFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldFilterInputType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBoardEpicSelectorImpl implements GitLabBoardEpicSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_TIME = "Time";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_IID = "iid";
    private static final String PARAM_STATE = "state";
    private static final String PARAM_CONFIDENTIAL = "confidential";
    private static final String PARAM_SUBSCRIBED = "subscribed";

    private final Cursor cursor;

    GitLabBoardEpicSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ancestors(
            final Paging paging,
            final GitLabBoardEpicAncestorsFilter filter,
            final Function<GitLabEpicSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "ancestors",
                child -> selection.apply(new GitLabEpicSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("timeframe", "Timeframe", filter.timeframe(), GitLabTimeframe::toVariable),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("in", "[IssuableSearchableField!]", filter.in(), GitLabIssuableSearchableField::value),
                Argument.of(PARAM_IID, "ID", filter.iid()),
                Argument.of("iids", "[ID!]", filter.iids()),
                Argument.of(PARAM_STATE, "EpicState", filter.state(), GitLabEpicState::value),
                Argument.of("sort", "EpicSort", filter.sort(), GitLabEpicSort::value),
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("labelName", "[String!]", filter.labelName()),
                Argument.of("milestoneTitle", TYPE_STRING, filter.milestoneTitle()),
                Argument.of("iidStartsWith", TYPE_STRING, filter.iidStartsWith()),
                Argument.of("includeAncestorGroups", TYPE_BOOLEAN, filter.includeAncestorGroups()),
                Argument.of("includeDescendantGroups", TYPE_BOOLEAN, filter.includeDescendantGroups()),
                Argument.of(PARAM_CONFIDENTIAL, TYPE_BOOLEAN, filter.confidential()),
                Argument.of("myReactionEmoji", TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        PARAM_SUBSCRIBED, "SubscriptionStatus", filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        "customField",
                        "[WorkItemWidgetCustomFieldFilterInputType!]",
                        filter.customField(),
                        GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("updatedAfter", TYPE_TIME, filter.updatedAfter()),
                Argument.of("updatedBefore", TYPE_TIME, filter.updatedBefore()),
                Argument.of("not", "NegatedEpicFilterInput", filter.not(), GitLabNegatedEpicFilterInput::toVariable),
                Argument.of("or", "UnionedEpicFilterInput", filter.or(), GitLabUnionedEpicFilterInput::toVariable),
                Argument.of("topLevelHierarchyOnly", TYPE_BOOLEAN, filter.topLevelHierarchyOnly()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ancestors(
            final Paging paging, final Function<GitLabEpicSelector, R> selection) {
        return ancestors(paging, GitLabBoardEpicAncestorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> awardEmoji(
            final Paging paging, final Function<GitLabAwardEmojiSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "awardEmoji",
                child -> selection.apply(new GitLabAwardEmojiSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Boolean blocked() {
        return cursor.scalar("blocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer blockedByCount() {
        return cursor.scalar("blockedByCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blockedByEpics(
            final Paging paging, final Function<GitLabEpicSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "blockedByEpics",
                child -> selection.apply(new GitLabEpicSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Integer blockingCount() {
        return cursor.scalar("blockingCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> children(
            final Paging paging,
            final GitLabBoardEpicChildrenFilter filter,
            final Function<GitLabEpicSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "children",
                child -> selection.apply(new GitLabEpicSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("timeframe", "Timeframe", filter.timeframe(), GitLabTimeframe::toVariable),
                Argument.of("search", TYPE_STRING, filter.search()),
                Argument.of("in", "[IssuableSearchableField!]", filter.in(), GitLabIssuableSearchableField::value),
                Argument.of(PARAM_IID, "ID", filter.iid()),
                Argument.of("iids", "[ID!]", filter.iids()),
                Argument.of(PARAM_STATE, "EpicState", filter.state(), GitLabEpicState::value),
                Argument.of("sort", "EpicSort", filter.sort(), GitLabEpicSort::value),
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("labelName", "[String!]", filter.labelName()),
                Argument.of("milestoneTitle", TYPE_STRING, filter.milestoneTitle()),
                Argument.of("iidStartsWith", TYPE_STRING, filter.iidStartsWith()),
                Argument.of("includeAncestorGroups", TYPE_BOOLEAN, filter.includeAncestorGroups()),
                Argument.of("includeDescendantGroups", TYPE_BOOLEAN, filter.includeDescendantGroups()),
                Argument.of(PARAM_CONFIDENTIAL, TYPE_BOOLEAN, filter.confidential()),
                Argument.of("myReactionEmoji", TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        PARAM_SUBSCRIBED, "SubscriptionStatus", filter.subscribed(), GitLabSubscriptionStatus::value),
                Argument.of(
                        "customField",
                        "[WorkItemWidgetCustomFieldFilterInputType!]",
                        filter.customField(),
                        GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("updatedAfter", TYPE_TIME, filter.updatedAfter()),
                Argument.of("updatedBefore", TYPE_TIME, filter.updatedBefore()),
                Argument.of("not", "NegatedEpicFilterInput", filter.not(), GitLabNegatedEpicFilterInput::toVariable),
                Argument.of("or", "UnionedEpicFilterInput", filter.or(), GitLabUnionedEpicFilterInput::toVariable),
                Argument.of("topLevelHierarchyOnly", TYPE_BOOLEAN, filter.topLevelHierarchyOnly()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> children(
            final Paging paging, final Function<GitLabEpicSelector, R> selection) {
        return children(paging, GitLabBoardEpicChildrenFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String color() {
        return cursor.scalar("color", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commenters(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commenters",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Boolean confidential() {
        return cursor.scalar(PARAM_CONFIDENTIAL, LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging,
            final GitLabBoardEpicCurrentUserTodosFilter filter,
            final Function<GitLabTodoSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "currentUserTodos",
                child -> selection.apply(new GitLabTodoSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_STATE, "TodoStateEnum", filter.state(), GitLabTodoStateEnum::value),
                Argument.of("noteId", "NoteID", filter.noteId()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> currentUserTodos(
            final Paging paging, final Function<GitLabTodoSelector, R> selection) {
        return currentUserTodos(
                paging, GitLabBoardEpicCurrentUserTodosFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R defaultProjectForIssueCreation(
            final Function<GitLabProjectSelector, R> selection) {
        return cursor.object(
                "defaultProjectForIssueCreation", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R descendantCounts(
            final Function<GitLabEpicDescendantCountSelector, R> selection) {
        return cursor.object(
                "descendantCounts", child -> selection.apply(new GitLabEpicDescendantCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R descendantWeightSum(
            final Function<GitLabEpicDescendantWeightsSelector, R> selection) {
        return cursor.object(
                "descendantWeightSum", child -> selection.apply(new GitLabEpicDescendantWeightsSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "discussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int downvotes() {
        return cursor.requiredScalar("downvotes", LeafType.INT);
    }

    @Override
    public @Nullable Instant dueDate() {
        return cursor.scalar("dueDate", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant dueDateFixed() {
        return cursor.scalar("dueDateFixed", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant dueDateFromInheritedSource() {
        return cursor.scalar("dueDateFromInheritedSource", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant dueDateFromMilestones() {
        return cursor.scalar("dueDateFromMilestones", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean dueDateIsFixed() {
        return cursor.scalar("dueDateIsFixed", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> events(
            final Paging paging, final Function<GitLabEventSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "events",
                child -> selection.apply(new GitLabEventSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public boolean hasChildren() {
        return cursor.requiredScalar("hasChildren", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasChildrenWithinTimeframe() {
        return cursor.requiredScalar("hasChildrenWithinTimeframe", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasIssues() {
        return cursor.requiredScalar("hasIssues", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasParent() {
        return cursor.requiredScalar("hasParent", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R healthStatus(
            final Function<GitLabEpicHealthStatusSelector, R> selection) {
        return cursor.object("healthStatus", child -> selection.apply(new GitLabEpicHealthStatusSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar(PARAM_IID, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging, final Function<GitLabEpicIssueSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "issues",
                child -> selection.apply(new GitLabEpicIssueSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging, final Function<GitLabLabelSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "labels",
                child -> selection.apply(new GitLabLabelSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> linkedWorkItems(
            final Paging paging,
            final GitLabBoardEpicLinkedWorkItemsFilter filter,
            final Function<GitLabLinkedWorkItemTypeSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "linkedWorkItems",
                child -> selection.apply(new GitLabLinkedWorkItemTypeSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        PARAM_FILTER,
                        "WorkItemRelatedLinkType",
                        filter.filter(),
                        GitLabWorkItemRelatedLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> linkedWorkItems(
            final Paging paging, final Function<GitLabLinkedWorkItemTypeSelector, R> selection) {
        return linkedWorkItems(
                paging, GitLabBoardEpicLinkedWorkItemsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabBoardEpicNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(paging, GitLabBoardEpicNotesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R parent(final Function<GitLabEpicSelector, R> selection) {
        return cursor.object("parent", child -> selection.apply(new GitLabEpicSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> participants(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "participants",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String reference(final GitLabBoardEpicReferenceFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("reference", LeafType.STRING, Argument.of("full", TYPE_BOOLEAN, filter.full()));
    }

    @Override
    public String reference() {
        return reference(GitLabBoardEpicReferenceFilterBuilder.builder().build());
    }

    @Override
    public @Nullable String relationPath() {
        return cursor.scalar("relationPath", LeafType.STRING);
    }

    @Override
    public @Nullable Integer relativePosition() {
        return cursor.scalar("relativePosition", LeafType.INT);
    }

    @Override
    public @Nullable Instant startDate() {
        return cursor.scalar("startDate", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant startDateFixed() {
        return cursor.scalar("startDateFixed", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant startDateFromInheritedSource() {
        return cursor.scalar("startDateFromInheritedSource", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant startDateFromMilestones() {
        return cursor.scalar("startDateFromMilestones", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean startDateIsFixed() {
        return cursor.scalar("startDateIsFixed", LeafType.BOOLEAN);
    }

    @Override
    public GitLabEpicState state() {
        return cursor.requiredScalar(PARAM_STATE, LeafType.ofEnum(GitLabEpicState::of, GitLabEpicState.ALL));
    }

    @Override
    public boolean subscribed() {
        return cursor.requiredScalar(PARAM_SUBSCRIBED, LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String textColor() {
        return cursor.scalar("textColor", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String titleHtml() {
        return cursor.scalar("titleHtml", LeafType.STRING);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public int upvotes() {
        return cursor.requiredScalar("upvotes", LeafType.INT);
    }

    @Override
    public int userDiscussionsCount() {
        return cursor.requiredScalar("userDiscussionsCount", LeafType.INT);
    }

    @Override
    public int userNotesCount() {
        return cursor.requiredScalar("userNotesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabEpicPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabEpicPermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R userPreferences(
            final Function<GitLabBoardEpicUserPreferencesSelector, R> selection) {
        return cursor.object(
                "userPreferences", child -> selection.apply(new GitLabBoardEpicUserPreferencesSelectorImpl(child)));
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }

    @Override
    public String workItemId() {
        return cursor.requiredScalar("workItemId", LeafType.STRING);
    }
}
