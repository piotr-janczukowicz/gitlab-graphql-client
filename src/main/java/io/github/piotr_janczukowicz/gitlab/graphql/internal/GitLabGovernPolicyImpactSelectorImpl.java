package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactUnavailableReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGovernPolicyImpactSelectorImpl implements GitLabGovernPolicyImpactSelector {

    private final Cursor cursor;

    GitLabGovernPolicyImpactSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean complete() {
        return cursor.requiredScalar("complete", LeafType.BOOLEAN);
    }

    @Override
    public int compliantCount() {
        return cursor.requiredScalar("compliantCount", LeafType.INT);
    }

    @Override
    public int projectsInScopeCount() {
        return cursor.requiredScalar("projectsInScopeCount", LeafType.INT);
    }

    @Override
    public @Nullable GitLabGovernPolicyImpactUnavailableReason unavailableReason() {
        return cursor.scalar(
                "unavailableReason",
                LeafType.ofEnum(
                        GitLabGovernPolicyImpactUnavailableReason::of,
                        GitLabGovernPolicyImpactUnavailableReason.UNSUPPORTED_RULE_TYPE));
    }

    @Override
    public int violatingCount() {
        return cursor.requiredScalar("violatingCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> violatingProjects(
            final Function<GitLabGovernPolicyImpactProjectSelector, R> selection) {
        return cursor.requiredList(
                "violatingProjects", child -> selection.apply(new GitLabGovernPolicyImpactProjectSelectorImpl(child)));
    }
}
