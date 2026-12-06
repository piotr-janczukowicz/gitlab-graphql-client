package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabKeySelector {

    Instant createdAt();

    Instant expiresAt();

    String id();

    String key();

    @Nullable String name();

    String title();

    @Nullable String webUrl();
}
