package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeCountsByStateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeDepthLimitReachedByTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHierarchyChildrenFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHierarchyChildrenFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetHierarchySelectorImpl implements GitLabWorkItemWidgetHierarchySelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetHierarchySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ancestors(
            final Paging paging, final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "ancestors",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> children(
            final Paging paging,
            final GitLabWorkItemWidgetHierarchyChildrenFilter filter,
            final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "children",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("state", "WorkItemState", filter.state(), GitLabWorkItemState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> children(
            final Paging paging, final Function<GitLabWorkItemSelector, R> selection) {
        return children(
                paging,
                GitLabWorkItemWidgetHierarchyChildrenFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> depthLimitReachedByType(
            final Function<GitLabWorkItemTypeDepthLimitReachedByTypeSelector, R> selection) {
        return cursor.requiredList(
                "depthLimitReachedByType",
                child -> selection.apply(new GitLabWorkItemTypeDepthLimitReachedByTypeSelectorImpl(child)));
    }

    @Override
    public boolean hasChildren() {
        return cursor.requiredScalar("hasChildren", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasParent() {
        return cursor.requiredScalar("hasParent", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R parent(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("parent", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> rolledUpCountsByType(
            final Function<GitLabWorkItemTypeCountsByStateSelector, R> selection) {
        return cursor.requiredList(
                "rolledUpCountsByType",
                child -> selection.apply(new GitLabWorkItemTypeCountsByStateSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
