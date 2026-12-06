package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapUserOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpsertUserBudgetCapOverridesPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpsertUserBudgetCapOverridesPayloadSelectorImpl
        implements GitLabUpsertUserBudgetCapOverridesPayloadSelector {

    private final Cursor cursor;

    GitLabUpsertUserBudgetCapOverridesPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> userOverrides(
            final Function<GitLabSubscriptionBudgetCapUserOverrideSelector, R> selection) {
        return cursor.list(
                "userOverrides",
                child -> selection.apply(new GitLabSubscriptionBudgetCapUserOverrideSelectorImpl(child)));
    }
}
