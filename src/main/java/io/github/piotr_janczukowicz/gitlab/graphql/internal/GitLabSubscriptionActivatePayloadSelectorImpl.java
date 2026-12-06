package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCurrentLicenseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionActivatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionFutureEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionActivatePayloadSelectorImpl implements GitLabSubscriptionActivatePayloadSelector {

    private final Cursor cursor;

    GitLabSubscriptionActivatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> futureSubscriptions(
            final Function<GitLabSubscriptionFutureEntrySelector, R> selection) {
        return cursor.list(
                "futureSubscriptions", child -> selection.apply(new GitLabSubscriptionFutureEntrySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R license(final Function<GitLabCurrentLicenseSelector, R> selection) {
        return cursor.object("license", child -> selection.apply(new GitLabCurrentLicenseSelectorImpl(child)));
    }
}
