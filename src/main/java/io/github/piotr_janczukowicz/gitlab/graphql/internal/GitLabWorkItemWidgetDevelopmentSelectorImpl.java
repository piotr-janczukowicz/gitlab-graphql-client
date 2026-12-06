package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFeatureFlagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemClosingMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedBranchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDevelopmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetDevelopmentSelectorImpl implements GitLabWorkItemWidgetDevelopmentSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabWorkItemWidgetDevelopmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> closingMergeRequests(
            final Paging paging, final Function<GitLabWorkItemClosingMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "closingMergeRequests",
                child -> selection.apply(new GitLabWorkItemClosingMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public int closingMergeRequestsCount() {
        return cursor.requiredScalar("closingMergeRequestsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> featureFlags(
            final Paging paging, final Function<GitLabFeatureFlagSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "featureFlags",
                child -> selection.apply(new GitLabFeatureFlagSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relatedBranches(
            final Paging paging, final Function<GitLabWorkItemRelatedBranchSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "relatedBranches",
                child -> selection.apply(new GitLabWorkItemRelatedBranchSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relatedMergeRequests(
            final Paging paging, final Function<GitLabMergeRequestSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "relatedMergeRequests",
                child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }

    @Override
    public boolean willAutoCloseByMergeRequest() {
        return cursor.requiredScalar("willAutoCloseByMergeRequest", LeafType.BOOLEAN);
    }
}
