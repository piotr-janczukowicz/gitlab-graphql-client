package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentActivityEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentTokenSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabClusterAgentActivityEventSelectorImpl implements GitLabClusterAgentActivityEventSelector {

    private final Cursor cursor;

    GitLabClusterAgentActivityEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentToken(
            final Function<GitLabClusterAgentTokenSelector, R> selection) {
        return cursor.object("agentToken", child -> selection.apply(new GitLabClusterAgentTokenSelectorImpl(child)));
    }

    @Override
    public @Nullable String kind() {
        return cursor.scalar("kind", LeafType.STRING);
    }

    @Override
    public @Nullable String level() {
        return cursor.scalar("level", LeafType.STRING);
    }

    @Override
    public @Nullable Instant recordedAt() {
        return cursor.scalar("recordedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
