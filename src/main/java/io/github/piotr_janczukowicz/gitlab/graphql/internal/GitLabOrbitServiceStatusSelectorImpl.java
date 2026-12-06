package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitServiceStatusSelectorImpl implements GitLabOrbitServiceStatusSelector {

    private final Cursor cursor;

    GitLabOrbitServiceStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> components(
            final Function<GitLabOrbitServiceComponentSelector, R> selection) {
        return cursor.requiredList(
                "components", child -> selection.apply(new GitLabOrbitServiceComponentSelectorImpl(child)));
    }

    @Override
    public GitLabOrbitServiceState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabOrbitServiceState::of, GitLabOrbitServiceState.HEALTHY));
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
