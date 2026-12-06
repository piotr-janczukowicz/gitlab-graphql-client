package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationPolicyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationPolicyUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEscalationPolicyUpdatePayloadSelectorImpl implements GitLabEscalationPolicyUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabEscalationPolicyUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R escalationPolicy(
            final Function<GitLabEscalationPolicyTypeSelector, R> selection) {
        return cursor.object(
                "escalationPolicy", child -> selection.apply(new GitLabEscalationPolicyTypeSelectorImpl(child)));
    }
}
