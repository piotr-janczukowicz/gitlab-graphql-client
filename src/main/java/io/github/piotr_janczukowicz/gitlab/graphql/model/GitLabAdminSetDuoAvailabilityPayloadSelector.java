package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAdminSetDuoAvailabilityPayloadSelector {

    @Nullable Boolean adminLocked();

    <R extends @Nullable Object> Connection<R> affectedAdminLockedDescendants(
            Paging paging, Function<GitLabAdminDuoAvailabilityLockedAncestorSelector, R> selection);

    @Nullable GitLabDuoAvailability availability();

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R conflictingAncestor(
            Function<GitLabAdminDuoAvailabilityLockedAncestorSelector, R> selection);

    List<String> errors();
}
