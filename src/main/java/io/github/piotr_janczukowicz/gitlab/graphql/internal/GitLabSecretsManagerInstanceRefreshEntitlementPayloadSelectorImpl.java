package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEntitlementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerInstanceRefreshEntitlementPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecretsManagerInstanceRefreshEntitlementPayloadSelectorImpl
        implements GitLabSecretsManagerInstanceRefreshEntitlementPayloadSelector {

    private final Cursor cursor;

    GitLabSecretsManagerInstanceRefreshEntitlementPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R entitlement(
            final Function<GitLabSecretsManagerEntitlementSelector, R> selection) {
        return cursor.object(
                "entitlement", child -> selection.apply(new GitLabSecretsManagerEntitlementSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
