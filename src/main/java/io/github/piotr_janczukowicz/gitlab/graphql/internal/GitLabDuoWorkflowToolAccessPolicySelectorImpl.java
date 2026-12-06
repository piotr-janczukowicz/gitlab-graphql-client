package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowFirstPartyToolPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolAccessPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowToolAccessPolicySelectorImpl implements GitLabDuoWorkflowToolAccessPolicySelector {

    private final Cursor cursor;

    GitLabDuoWorkflowToolAccessPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> allow() {
        return cursor.requiredScalarList("allow", LeafType.STRING);
    }

    @Override
    public List<String> ask() {
        return cursor.requiredScalarList("ask", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean ceiling() {
        return cursor.scalar("ceiling", LeafType.BOOLEAN);
    }

    @Override
    public List<String> deny() {
        return cursor.requiredScalarList("deny", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> firstPartyTools(
            final Function<GitLabDuoWorkflowFirstPartyToolPermissionSelector, R> selection) {
        return cursor.list(
                "firstPartyTools",
                child -> selection.apply(new GitLabDuoWorkflowFirstPartyToolPermissionSelectorImpl(child)));
    }

    @Override
    public List<String> promote() {
        return cursor.scalarList("promote", LeafType.STRING);
    }
}
