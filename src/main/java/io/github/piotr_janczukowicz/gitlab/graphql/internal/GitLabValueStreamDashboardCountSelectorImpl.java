package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamDashboardCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamDashboardMetric;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamDashboardCountSelectorImpl implements GitLabValueStreamDashboardCountSelector {

    private final Cursor cursor;

    GitLabValueStreamDashboardCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }

    @Override
    public GitLabValueStreamDashboardMetric identifier() {
        return cursor.requiredScalar(
                "identifier",
                LeafType.ofEnum(GitLabValueStreamDashboardMetric::of, GitLabValueStreamDashboardMetric.PROJECTS));
    }

    @Override
    public @Nullable Instant recordedAt() {
        return cursor.scalar("recordedAt", LeafType.INSTANT);
    }
}
