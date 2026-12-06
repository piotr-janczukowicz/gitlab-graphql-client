package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAdminDuoAvailabilityNamespaceSelector {

    boolean adminLocked();

    GitLabDuoAvailability duoAvailability();

    String fullPath();

    String id();

    GitLabDuoAvailability inheritedValue();

    <R extends @Nullable Object> @Nullable R lockedByAncestor(
            Function<GitLabAdminDuoAvailabilityLockedAncestorSelector, R> selection);

    String name();
}
