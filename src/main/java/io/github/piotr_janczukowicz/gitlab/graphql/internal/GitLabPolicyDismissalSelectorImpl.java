package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyDismissalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyDismissalSelectorImpl implements GitLabPolicyDismissalSelector {

    private final Cursor cursor;

    GitLabPolicyDismissalSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityPolicy(
            final Function<GitLabSecurityPolicySelector, R> selection) {
        return cursor.object("securityPolicy", child -> selection.apply(new GitLabSecurityPolicySelectorImpl(child)));
    }
}
