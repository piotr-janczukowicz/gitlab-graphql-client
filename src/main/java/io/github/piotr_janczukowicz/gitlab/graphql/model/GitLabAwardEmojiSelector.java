package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAwardEmojiSelector {

    String description();

    @Nullable String emoji();

    String name();

    String unicode();

    String unicodeVersion();

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);
}
