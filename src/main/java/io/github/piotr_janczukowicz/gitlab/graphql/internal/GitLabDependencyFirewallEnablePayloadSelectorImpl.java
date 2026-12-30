package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnablePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyFirewallEnablePayloadSelectorImpl implements GitLabDependencyFirewallEnablePayloadSelector {

    private final Cursor cursor;

    GitLabDependencyFirewallEnablePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependencyFirewall(
            final Function<GitLabDependencyFirewallSelector, R> selection) {
        return cursor.object(
                "dependencyFirewall", child -> selection.apply(new GitLabDependencyFirewallSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
