package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAscpComponentSelector {

    Instant createdAt();

    <R extends @Nullable Object> Connection<R> dependencies(
            Paging paging, Function<GitLabAscpComponentSelector, R> selection);

    @Nullable String description();

    @Nullable String expectedUserBehavior();

    String id();

    <R extends @Nullable Object> R scan(Function<GitLabAscpScanSelector, R> selection);

    <R extends @Nullable Object> @Nullable R securityContext(Function<GitLabAscpSecurityContextSelector, R> selection);

    String subDirectory();

    String title();

    Instant updatedAt();
}
