package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEnablementCheckSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEnablementSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowEnablementSelectorImpl implements GitLabDuoWorkflowEnablementSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowEnablementSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> checks(
            final Function<GitLabDuoWorkflowEnablementCheckSelector, R> selection) {
        return cursor.list("checks", child -> selection.apply(new GitLabDuoWorkflowEnablementCheckSelectorImpl(child)));
    }

    @Override
    public boolean createDuoWorkflowForCiAllowed() {
        return cursor.requiredScalar("createDuoWorkflowForCiAllowed", LeafType.BOOLEAN);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public List<String> enabledFoundationalFlows() {
        return cursor.scalarList("enabledFoundationalFlows", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean foundationalFlowsEnabled() {
        return cursor.scalar("foundationalFlowsEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean remoteFlowsEnabled() {
        return cursor.scalar("remoteFlowsEnabled", LeafType.BOOLEAN);
    }
}
