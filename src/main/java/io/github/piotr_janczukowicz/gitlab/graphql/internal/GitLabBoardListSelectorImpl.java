package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardIssueInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListIssuesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListIssuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabListLimitMetric;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBoardListSelectorImpl implements GitLabBoardListSelector {

    private final Cursor cursor;

    GitLabBoardListSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignee(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("assignee", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean collapsed() {
        return cursor.scalar("collapsed", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging,
            final GitLabBoardListIssuesFilter filter,
            final Function<GitLabIssueSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "issues",
                child -> selection.apply(new GitLabIssueSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("filters", "BoardIssueInput", filter.filters(), GitLabBoardIssueInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final Paging paging, final Function<GitLabIssueSelector, R> selection) {
        return issues(paging, GitLabBoardListIssuesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer issuesCount() {
        return cursor.scalar("issuesCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R iteration(final Function<GitLabIterationSelector, R> selection) {
        return cursor.object("iteration", child -> selection.apply(new GitLabIterationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R label(final Function<GitLabLabelSelector, R> selection) {
        return cursor.object("label", child -> selection.apply(new GitLabLabelSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabListLimitMetric limitMetric() {
        return cursor.scalar(
                "limitMetric", LeafType.ofEnum(GitLabListLimitMetric::of, GitLabListLimitMetric.ALL_METRICS));
    }

    @Override
    public String listType() {
        return cursor.requiredScalar("listType", LeafType.STRING);
    }

    @Override
    public @Nullable Integer maxIssueCount() {
        return cursor.scalar("maxIssueCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer maxIssueWeight() {
        return cursor.scalar("maxIssueWeight", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R milestone(final Function<GitLabMilestoneSelector, R> selection) {
        return cursor.object("milestone", child -> selection.apply(new GitLabMilestoneSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer position() {
        return cursor.scalar("position", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(final Function<GitLabWorkItemStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitLabWorkItemStatusSelectorImpl(child)));
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger totalIssueWeight() {
        return cursor.scalar("totalIssueWeight", LeafType.BIG_INTEGER);
    }
}
