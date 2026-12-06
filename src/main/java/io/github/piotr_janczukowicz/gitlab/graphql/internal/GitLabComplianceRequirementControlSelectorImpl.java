package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementControlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabControlExpressionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceRequirementControlSelectorImpl implements GitLabComplianceRequirementControlSelector {

    private final Cursor cursor;

    GitLabComplianceRequirementControlSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> controlExpressions(
            final Function<GitLabControlExpressionSelector, R> selection) {
        return cursor.requiredList(
                "controlExpressions", child -> selection.apply(new GitLabControlExpressionSelectorImpl(child)));
    }
}
