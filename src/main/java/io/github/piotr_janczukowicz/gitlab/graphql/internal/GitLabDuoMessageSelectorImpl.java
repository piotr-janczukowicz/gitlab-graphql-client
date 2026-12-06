package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoMessageSelectorImpl implements GitLabDuoMessageSelector {

    private final Cursor cursor;

    GitLabDuoMessageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> additionalContext(
            final Function<GitLabAiAdditionalContextSelector, R> selection) {
        return cursor.list(
                "additionalContext", child -> selection.apply(new GitLabAiAdditionalContextSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer alternativeCount() {
        return cursor.scalar("alternativeCount", LeafType.INT);
    }

    @Override
    public @Nullable String componentName() {
        return cursor.scalar("componentName", LeafType.STRING);
    }

    @Override
    public String content() {
        return cursor.requiredScalar("content", LeafType.STRING);
    }

    @Override
    public @Nullable String correlationId() {
        return cursor.scalar("correlationId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDuoMessageKind kind() {
        return cursor.scalar("kind", LeafType.ofEnum(GitLabDuoMessageKind::of, GitLabDuoMessageKind.PROMPT));
    }

    @Override
    public @Nullable String messageId() {
        return cursor.scalar("messageId", LeafType.STRING);
    }

    @Override
    public @Nullable String messageSubType() {
        return cursor.scalar("messageSubType", LeafType.STRING);
    }

    @Override
    public String messageType() {
        return cursor.requiredScalar("messageType", LeafType.STRING);
    }

    @Override
    public @Nullable String parentTs() {
        return cursor.scalar("parentTs", LeafType.STRING);
    }

    @Override
    public @Nullable String role() {
        return cursor.scalar("role", LeafType.STRING);
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public @Nullable String subsessionId() {
        return cursor.scalar("subsessionId", LeafType.STRING);
    }

    @Override
    public @Nullable String threadTs() {
        return cursor.scalar("threadTs", LeafType.STRING);
    }

    @Override
    public @Nullable String timestamp() {
        return cursor.scalar("timestamp", LeafType.STRING);
    }

    @Override
    public @Nullable String toolInfo() {
        return cursor.scalar("toolInfo", LeafType.STRING);
    }
}
