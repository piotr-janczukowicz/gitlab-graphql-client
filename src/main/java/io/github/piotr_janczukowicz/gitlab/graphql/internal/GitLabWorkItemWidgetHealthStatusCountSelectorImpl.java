package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHealthStatusCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWorkItemWidgetHealthStatusCountSelectorImpl implements GitLabWorkItemWidgetHealthStatusCountSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetHealthStatusCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public GitLabHealthStatus healthStatus() {
        return cursor.requiredScalar(
                "healthStatus", LeafType.ofEnum(GitLabHealthStatus::of, GitLabHealthStatus.ON_TRACK));
    }
}
