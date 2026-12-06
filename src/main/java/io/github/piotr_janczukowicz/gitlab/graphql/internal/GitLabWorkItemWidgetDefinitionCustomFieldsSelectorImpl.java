package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemCustomFieldValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionCustomFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetDefinitionCustomFieldsSelectorImpl
        implements GitLabWorkItemWidgetDefinitionCustomFieldsSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetDefinitionCustomFieldsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> customFieldValues(
            final Function<GitLabWorkItemCustomFieldValueSelector, R> selection) {
        return cursor.list(
                "customFieldValues", child -> selection.apply(new GitLabWorkItemCustomFieldValueSelectorImpl(child)));
    }

    @Override
    public GitLabWorkItemWidgetType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
