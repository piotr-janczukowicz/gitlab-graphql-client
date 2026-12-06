package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageProductFlowTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageProductSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageProductSelectorImpl implements GitLabSubscriptionUsageProductSelector {

    private final Cursor cursor;

    GitLabSubscriptionUsageProductSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> List<R> flowTypes(
            final Function<GitLabSubscriptionUsageProductFlowTypeSelector, R> selection) {
        return cursor.requiredList(
                "flowTypes", child -> selection.apply(new GitLabSubscriptionUsageProductFlowTypeSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }
}
