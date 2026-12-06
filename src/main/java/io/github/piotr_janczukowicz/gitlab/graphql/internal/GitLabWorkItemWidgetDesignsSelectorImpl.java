package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignCollectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDesignsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetDesignsSelectorImpl implements GitLabWorkItemWidgetDesignsSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDesignsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R designCollection(
            final Function<GitLabDesignCollectionSelector, R> selection) {
        return cursor.object(
                "designCollection", child -> selection.apply(new GitLabDesignCollectionSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
