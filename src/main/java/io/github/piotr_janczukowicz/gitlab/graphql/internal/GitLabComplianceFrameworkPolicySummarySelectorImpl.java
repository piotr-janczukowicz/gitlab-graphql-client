package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkPolicySummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceFrameworkPolicySummarySelectorImpl
        implements GitLabComplianceFrameworkPolicySummarySelector {

    private final Cursor cursor;

    GitLabComplianceFrameworkPolicySummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean hasActiveProjects() {
        return cursor.requiredScalar("hasActiveProjects", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R source(
            final Function<GitLabSecurityPolicySourceSelector, R> selection) {
        return cursor.object("source", child -> selection.apply(new GitLabSecurityPolicySourceSelectorImpl(child)));
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }
}
