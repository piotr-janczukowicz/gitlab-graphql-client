package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageFlowTypeInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageProductSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUserCreditsUsageProductSelectorImpl
        implements GitLabSubscriptionUserCreditsUsageProductSelector {

    private final Cursor cursor;

    GitLabSubscriptionUserCreditsUsageProductSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> flowTypes(
            final Function<GitLabSubscriptionUsageFlowTypeInfoSelector, R> selection) {
        return cursor.requiredList(
                "flowTypes", child -> selection.apply(new GitLabSubscriptionUsageFlowTypeInfoSelectorImpl(child)));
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
