package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleLastModifiedSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyFirewallRuleLastModifiedSelectorImpl
        implements GitLabDependencyFirewallRuleLastModifiedSelector {

    private final Cursor cursor;

    GitLabDependencyFirewallRuleLastModifiedSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant at() {
        return cursor.scalar("at", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R by(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("by", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
