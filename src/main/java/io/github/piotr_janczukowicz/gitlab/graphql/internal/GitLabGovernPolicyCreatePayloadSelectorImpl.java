package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGovernPolicyCreatePayloadSelectorImpl implements GitLabGovernPolicyCreatePayloadSelector {

    private final Cursor cursor;

    GitLabGovernPolicyCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R policy(final Function<GitLabGovernPolicySelector, R> selection) {
        return cursor.object("policy", child -> selection.apply(new GitLabGovernPolicySelectorImpl(child)));
    }
}
