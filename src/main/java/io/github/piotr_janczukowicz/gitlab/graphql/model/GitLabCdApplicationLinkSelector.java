package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdApplicationLinkSelector {

    <R extends @Nullable Object> R application(Function<GitLabCdApplicationSelector, R> selection);

    Instant createdAt();

    String id();

    GitLabCdApplicationLinkType linkType();

    String name();

    Instant updatedAt();

    String url();
}
