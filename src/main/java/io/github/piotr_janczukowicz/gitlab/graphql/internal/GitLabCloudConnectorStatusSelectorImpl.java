package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCloudConnectorProbeResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCloudConnectorStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCloudConnectorStatusSelectorImpl implements GitLabCloudConnectorStatusSelector {

    private final Cursor cursor;

    GitLabCloudConnectorStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> probeResults(
            final Function<GitLabCloudConnectorProbeResultSelector, R> selection) {
        return cursor.list(
                "probeResults", child -> selection.apply(new GitLabCloudConnectorProbeResultSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean success() {
        return cursor.scalar("success", LeafType.BOOLEAN);
    }
}
