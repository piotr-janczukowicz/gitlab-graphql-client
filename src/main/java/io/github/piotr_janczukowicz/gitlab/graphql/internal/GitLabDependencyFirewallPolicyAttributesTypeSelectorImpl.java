package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyFirewallPolicyAttributesTypeSelectorImpl
        implements GitLabDependencyFirewallPolicyAttributesTypeSelector {

    private final Cursor cursor;

    GitLabDependencyFirewallPolicyAttributesTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitLabSecurityPolicySourceSelector, R> selection) {
        return cursor.requiredObject(
                "source", child -> selection.apply(new GitLabSecurityPolicySourceSelectorImpl(child)));
    }
}
