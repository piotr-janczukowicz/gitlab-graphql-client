package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAwardEmojiTogglePayloadSelector {

    <R extends @Nullable Object> @Nullable R awardEmoji(Function<GitLabAwardEmojiSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();

    boolean toggledOn();
}
