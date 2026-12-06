package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetAwardEmojiSelector {

    <R extends @Nullable Object> Connection<R> awardEmoji(
            Paging paging, Function<GitLabAwardEmojiSelector, R> selection);

    int downvotes();

    @Nullable String newCustomEmojiPath();

    @Nullable GitLabWorkItemWidgetType type();

    int upvotes();
}
