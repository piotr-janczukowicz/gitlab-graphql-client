package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionWeightSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetWeightSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetWeightSelectorImpl implements GitLabWorkItemWidgetWeightSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetWeightSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer rolledUpCompletedWeight() {
        return cursor.scalar("rolledUpCompletedWeight", LeafType.INT);
    }

    @Override
    public @Nullable Integer rolledUpWeight() {
        return cursor.scalar("rolledUpWeight", LeafType.INT);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }

    @Override
    public @Nullable Integer weight() {
        return cursor.scalar("weight", LeafType.INT);
    }

    @Deprecated(since = "18.11")
    @Override
    public <R extends @Nullable Object> @Nullable R widgetDefinition(
            final Function<GitLabWorkItemWidgetDefinitionWeightSelector, R> selection) {
        return cursor.object(
                "widgetDefinition",
                child -> selection.apply(new GitLabWorkItemWidgetDefinitionWeightSelectorImpl(child)));
    }
}
