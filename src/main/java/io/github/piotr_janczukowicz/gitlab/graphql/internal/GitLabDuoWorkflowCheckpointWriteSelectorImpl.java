package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowCheckpointWriteSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowCheckpointWriteSelectorImpl implements GitLabDuoWorkflowCheckpointWriteSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowCheckpointWriteSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String channel() {
        return cursor.requiredScalar("channel", LeafType.STRING);
    }

    @Override
    public String data() {
        return cursor.requiredScalar("data", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer idx() {
        return cursor.scalar("idx", LeafType.INT);
    }

    @Override
    public String task() {
        return cursor.requiredScalar("task", LeafType.STRING);
    }

    @Override
    public String threadTs() {
        return cursor.requiredScalar("threadTs", LeafType.STRING);
    }

    @Override
    public String writeType() {
        return cursor.requiredScalar("writeType", LeafType.STRING);
    }
}
