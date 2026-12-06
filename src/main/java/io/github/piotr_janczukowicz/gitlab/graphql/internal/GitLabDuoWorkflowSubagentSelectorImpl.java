package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSubagentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabDuoWorkflowSubagentSelectorImpl implements GitLabDuoWorkflowSubagentSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowSubagentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<String> tools() {
        return cursor.requiredScalarList("tools", LeafType.STRING);
    }
}
