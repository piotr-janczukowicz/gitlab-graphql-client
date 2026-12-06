package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSecurityTrackedRefSelector {

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    String id();

    boolean isDefault();

    boolean isProtected();

    String name();

    GitLabSecurityTrackedRefType refType();

    GitLabSecurityTrackedRefState state();

    Instant trackedAt();

    int vulnerabilitiesCount();
}
