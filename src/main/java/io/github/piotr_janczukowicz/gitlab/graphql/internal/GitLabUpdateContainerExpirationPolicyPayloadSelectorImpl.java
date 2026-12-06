package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerTagsExpirationPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateContainerExpirationPolicyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateContainerExpirationPolicyPayloadSelectorImpl
        implements GitLabUpdateContainerExpirationPolicyPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateContainerExpirationPolicyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Deprecated(since = "17.5")
    @Override
    public <R extends @Nullable Object> @Nullable R containerExpirationPolicy(
            final Function<GitLabContainerExpirationPolicySelector, R> selection) {
        return cursor.object(
                "containerExpirationPolicy",
                child -> selection.apply(new GitLabContainerExpirationPolicySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containerTagsExpirationPolicy(
            final Function<GitLabContainerTagsExpirationPolicySelector, R> selection) {
        return cursor.object(
                "containerTagsExpirationPolicy",
                child -> selection.apply(new GitLabContainerTagsExpirationPolicySelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
