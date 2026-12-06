package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiSubscriptionsProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSubscriptionCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSubscriptionCreatePayloadSelectorImpl
        implements GitLabProjectSubscriptionCreatePayloadSelector {

    private final Cursor cursor;

    GitLabProjectSubscriptionCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R subscription(
            final Function<GitLabCiSubscriptionsProjectSelector, R> selection) {
        return cursor.object(
                "subscription", child -> selection.apply(new GitLabCiSubscriptionsProjectSelectorImpl(child)));
    }
}
