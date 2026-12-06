package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminSidekiqQueuesDeleteJobsPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeleteJobsResponseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAdminSidekiqQueuesDeleteJobsPayloadSelectorImpl
        implements GitLabAdminSidekiqQueuesDeleteJobsPayloadSelector {

    private final Cursor cursor;

    GitLabAdminSidekiqQueuesDeleteJobsPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R result(
            final Function<GitLabDeleteJobsResponseSelector, R> selection) {
        return cursor.object("result", child -> selection.apply(new GitLabDeleteJobsResponseSelectorImpl(child)));
    }
}
