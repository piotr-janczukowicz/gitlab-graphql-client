package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLinkedWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemRelatedLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetLinkedItemsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetLinkedItemsSelectorImpl implements GitLabWorkItemWidgetLinkedItemsSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetLinkedItemsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public @Nullable Integer blockingCount() {
        return cursor.scalar("blockingCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> linkedItems(
            final Paging paging,
            final GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter filter,
            final Function<GitLabLinkedWorkItemTypeSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "linkedItems",
                child -> selection.apply(new GitLabLinkedWorkItemTypeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "filter", "WorkItemRelatedLinkType", filter.filter(), GitLabWorkItemRelatedLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> linkedItems(
            final Paging paging, final Function<GitLabLinkedWorkItemTypeSelector, R> selection) {
        return linkedItems(
                paging,
                GitLabWorkItemWidgetLinkedItemsLinkedItemsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
