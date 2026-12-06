package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageExtrasSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiMessageSelectorImpl implements GitLabAiMessageSelector {

    private final Cursor cursor;

    GitLabAiMessageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer chunkId() {
        return cursor.scalar("chunkId", LeafType.INT);
    }

    @Override
    public @Nullable String content() {
        return cursor.scalar("content", LeafType.STRING);
    }

    @Override
    public @Nullable String contentHtml() {
        return cursor.scalar("contentHtml", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.scalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R extras(final Function<GitLabAiMessageExtrasSelector, R> selection) {
        return cursor.object("extras", child -> selection.apply(new GitLabAiMessageExtrasSelectorImpl(child)));
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String requestId() {
        return cursor.scalar("requestId", LeafType.STRING);
    }

    @Override
    public GitLabAiMessageRole role() {
        return cursor.requiredScalar("role", LeafType.ofEnum(GitLabAiMessageRole::of, GitLabAiMessageRole.USER));
    }

    @Override
    public @Nullable String threadId() {
        return cursor.scalar("threadId", LeafType.STRING);
    }

    @Override
    public Instant timestamp() {
        return cursor.requiredScalar("timestamp", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabAiMessageType type() {
        return cursor.scalar("type", LeafType.ofEnum(GitLabAiMessageType::of, GitLabAiMessageType.TOOL));
    }
}
