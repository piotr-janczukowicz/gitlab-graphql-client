package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetDefinitionHierarchySelectorImpl
        implements GitLabWorkItemWidgetDefinitionHierarchySelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDefinitionHierarchySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> allowedChildTypes(
            final Paging paging, final Function<GitLabWorkItemTypeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "allowedChildTypes",
                child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> allowedParentTypes(
            final Paging paging, final Function<GitLabWorkItemTypeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "allowedParentTypes",
                child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Boolean autoExpandTreeOnMove() {
        return cursor.scalar("autoExpandTreeOnMove", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean propagatesMilestone() {
        return cursor.scalar("propagatesMilestone", LeafType.BOOLEAN);
    }

    @Override
    public GitLabWorkItemWidgetType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
