package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetAwardEmojiSelectorImpl implements GitLabWorkItemWidgetAwardEmojiSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetAwardEmojiSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> awardEmoji(
            final Paging paging, final Function<GitLabAwardEmojiSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "awardEmoji",
                child -> selection.apply(new GitLabAwardEmojiSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public int downvotes() {
        return cursor.requiredScalar("downvotes", LeafType.INT);
    }

    @Override
    public @Nullable String newCustomEmojiPath() {
        return cursor.scalar("newCustomEmojiPath", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }

    @Override
    public int upvotes() {
        return cursor.requiredScalar("upvotes", LeafType.INT);
    }
}
