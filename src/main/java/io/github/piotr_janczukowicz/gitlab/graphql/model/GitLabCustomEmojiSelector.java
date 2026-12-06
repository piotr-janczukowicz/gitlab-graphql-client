package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomEmojiSelector {

    Instant createdAt();

    boolean external();

    String id();

    String name();

    String url();

    <R extends @Nullable Object> R userPermissions(Function<GitLabCustomEmojiPermissionsSelector, R> selection);
}
