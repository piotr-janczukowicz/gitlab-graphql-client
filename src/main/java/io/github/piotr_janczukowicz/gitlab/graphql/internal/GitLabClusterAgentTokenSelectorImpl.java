package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentTokenStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentTokenSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabClusterAgentTokenSelectorImpl implements GitLabClusterAgentTokenSelector {

    private final Cursor cursor;

    GitLabClusterAgentTokenSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R clusterAgent(
            final Function<GitLabClusterAgentSelector, R> selection) {
        return cursor.object("clusterAgent", child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdByUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastUsedAt() {
        return cursor.scalar("lastUsedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabAgentTokenStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabAgentTokenStatus::of, GitLabAgentTokenStatus.ACTIVE));
    }
}
