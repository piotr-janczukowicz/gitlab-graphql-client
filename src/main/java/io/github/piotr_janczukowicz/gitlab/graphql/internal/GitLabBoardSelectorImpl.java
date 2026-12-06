package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardIssueInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBoardSelectorImpl implements GitLabBoardSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabBoardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignee(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("assignee", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> epics(
            final Paging paging,
            final GitLabBoardEpicsFilter filter,
            final Function<GitLabBoardEpicSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "epics",
                child -> selection.apply(new GitLabBoardEpicSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "issueFilters", "BoardIssueInput", filter.issueFilters(), GitLabBoardIssueInput::toVariable),
                Argument.of("sort", "EpicSort", filter.sort(), GitLabEpicSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> epics(
            final Paging paging, final Function<GitLabBoardEpicSelector, R> selection) {
        return epics(paging, GitLabBoardEpicsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Boolean hideBacklogList() {
        return cursor.scalar("hideBacklogList", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean hideClosedList() {
        return cursor.scalar("hideClosedList", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R iteration(final Function<GitLabIterationSelector, R> selection) {
        return cursor.object("iteration", child -> selection.apply(new GitLabIterationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R iterationCadence(
            final Function<GitLabIterationCadenceSelector, R> selection) {
        return cursor.object(
                "iterationCadence", child -> selection.apply(new GitLabIterationCadenceSelectorImpl(child)));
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
    public <R extends @Nullable Object> Connection<R> lists(
            final Paging paging,
            final GitLabBoardListsFilter filter,
            final Function<GitLabBoardListSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "lists",
                child -> selection.apply(new GitLabBoardListSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("id", "ListID", filter.id()),
                Argument.of(
                        "issueFilters", "BoardIssueInput", filter.issueFilters(), GitLabBoardIssueInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> lists(
            final Paging paging, final Function<GitLabBoardListSelector, R> selection) {
        return lists(paging, GitLabBoardListsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(final Function<GitLabMilestoneSelector, R> selection) {
        return cursor.object("milestone", child -> selection.apply(new GitLabMilestoneSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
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
    public @Nullable Integer weight() {
        return cursor.scalar("weight", LeafType.INT);
    }
}
