package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesCleanupPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdatePackagesCleanupPolicyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdatePackagesCleanupPolicyPayloadSelectorImpl
        implements GitLabUpdatePackagesCleanupPolicyPayloadSelector {

    private final Cursor cursor;

    GitLabUpdatePackagesCleanupPolicyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R packagesCleanupPolicy(
            final Function<GitLabPackagesCleanupPolicySelector, R> selection) {
        return cursor.object(
                "packagesCleanupPolicy", child -> selection.apply(new GitLabPackagesCleanupPolicySelectorImpl(child)));
    }
}
