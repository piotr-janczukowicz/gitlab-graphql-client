package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowGroupEnablementSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowGroupEnablementSelectorImpl implements GitLabDuoWorkflowGroupEnablementSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowGroupEnablementSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> enabledFoundationalFlows() {
        return cursor.scalarList("enabledFoundationalFlows", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean foundationalFlowsEnabled() {
        return cursor.scalar("foundationalFlowsEnabled", LeafType.BOOLEAN);
    }
}
