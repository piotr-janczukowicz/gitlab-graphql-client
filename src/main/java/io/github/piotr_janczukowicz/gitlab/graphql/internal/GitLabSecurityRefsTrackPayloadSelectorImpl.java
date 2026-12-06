package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityRefsTrackPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityRefsTrackPayloadSelectorImpl implements GitLabSecurityRefsTrackPayloadSelector {

    private final Cursor cursor;

    GitLabSecurityRefsTrackPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> trackedRefs(
            final Function<GitLabSecurityTrackedRefSelector, R> selection) {
        return cursor.list("trackedRefs", child -> selection.apply(new GitLabSecurityTrackedRefSelectorImpl(child)));
    }
}
