package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHealthStatusCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHealthStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetHealthStatusSelectorImpl implements GitLabWorkItemWidgetHealthStatusSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetHealthStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabHealthStatus healthStatus() {
        return cursor.scalar("healthStatus", LeafType.ofEnum(GitLabHealthStatus::of, GitLabHealthStatus.ON_TRACK));
    }

    @Override
    public <R extends @Nullable Object> List<R> rolledUpHealthStatus(
            final Function<GitLabWorkItemWidgetHealthStatusCountSelector, R> selection) {
        return cursor.list(
                "rolledUpHealthStatus",
                child -> selection.apply(new GitLabWorkItemWidgetHealthStatusCountSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
