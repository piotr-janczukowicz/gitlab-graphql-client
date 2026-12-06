package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentWarningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConnectedAgentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabConnectedAgentSelectorImpl implements GitLabConnectedAgentSelector {

    private final Cursor cursor;

    GitLabConnectedAgentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant connectedAt() {
        return cursor.scalar("connectedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable BigInteger connectionId() {
        return cursor.scalar("connectionId", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R metadata(final Function<GitLabAgentMetadataSelector, R> selection) {
        return cursor.object("metadata", child -> selection.apply(new GitLabAgentMetadataSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> warnings(final Function<GitLabAgentWarningSelector, R> selection) {
        return cursor.list("warnings", child -> selection.apply(new GitLabAgentWarningSelectorImpl(child)));
    }
}
