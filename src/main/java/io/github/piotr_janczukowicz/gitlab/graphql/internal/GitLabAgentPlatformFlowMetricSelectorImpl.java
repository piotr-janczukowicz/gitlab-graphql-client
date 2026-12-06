package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformFlowMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAgentPlatformFlowMetricSelectorImpl implements GitLabAgentPlatformFlowMetricSelector {

    private final Cursor cursor;

    GitLabAgentPlatformFlowMetricSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double completionRate() {
        return cursor.scalar("completionRate", LeafType.FLOAT);
    }

    @Override
    public String flowType() {
        return cursor.requiredScalar("flowType", LeafType.STRING);
    }

    @Override
    public @Nullable Double medianExecutionTime() {
        return cursor.scalar("medianExecutionTime", LeafType.FLOAT);
    }

    @Override
    public int sessionsCount() {
        return cursor.requiredScalar("sessionsCount", LeafType.INT);
    }

    @Override
    public int usersCount() {
        return cursor.requiredScalar("usersCount", LeafType.INT);
    }
}
