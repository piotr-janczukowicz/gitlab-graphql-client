package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemCustomFieldValueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetCustomFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetCustomFieldsSelectorImpl implements GitLabWorkItemWidgetCustomFieldsSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetCustomFieldsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> customFieldValues(
            final GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilter filter,
            final Function<GitLabWorkItemCustomFieldValueSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.list(
                "customFieldValues",
                child -> selection.apply(new GitLabWorkItemCustomFieldValueSelectorImpl(child)),
                Argument.of("customFieldIds", "[IssuablesCustomFieldID!]", filter.customFieldIds()));
    }

    @Override
    public <R extends @Nullable Object> List<R> customFieldValues(
            final Function<GitLabWorkItemCustomFieldValueSelector, R> selection) {
        return customFieldValues(
                GitLabWorkItemWidgetCustomFieldsCustomFieldValuesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
