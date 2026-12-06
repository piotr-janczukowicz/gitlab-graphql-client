package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyImageTtlGroupPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelectorImpl
        implements GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateDependencyProxyImageTtlGroupPolicyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependencyProxyImageTtlPolicy(
            final Function<GitLabDependencyProxyImageTtlGroupPolicySelector, R> selection) {
        return cursor.object(
                "dependencyProxyImageTtlPolicy",
                child -> selection.apply(new GitLabDependencyProxyImageTtlGroupPolicySelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
