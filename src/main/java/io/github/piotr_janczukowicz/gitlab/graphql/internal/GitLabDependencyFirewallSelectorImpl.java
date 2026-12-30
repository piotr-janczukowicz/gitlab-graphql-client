package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDependencyFirewallSelectorImpl implements GitLabDependencyFirewallSelector {

    private final Cursor cursor;

    GitLabDependencyFirewallSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabDependencyFirewallStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabDependencyFirewallStatus::of, GitLabDependencyFirewallStatus.OFF));
    }
}
