package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAgentIdentitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAgentIdentityStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiExternalAgentType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiAgentIdentitySelectorImpl implements GitLabAiAgentIdentitySelector {

    private final Cursor cursor;

    GitLabAiAgentIdentitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiExternalAgentType agentType() {
        return cursor.requiredScalar(
                "agentType", LeafType.ofEnum(GitLabAiExternalAgentType::of, GitLabAiExternalAgentType.CLAUDE_CODE));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastSyncedAt() {
        return cursor.scalar("lastSyncedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant revokedAt() {
        return cursor.scalar("revokedAt", LeafType.INSTANT);
    }

    @Override
    public int sessionCount() {
        return cursor.requiredScalar("sessionCount", LeafType.INT);
    }

    @Override
    public GitLabAiAgentIdentityStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabAiAgentIdentityStatus::of, GitLabAiAgentIdentityStatus.ACTIVE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
