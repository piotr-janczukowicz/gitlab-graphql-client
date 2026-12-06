package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabImportSourceUserSelector {

    Instant createdAt();

    String id();

    GitLabImportSource importType();

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R placeholderUser(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reassignToUser(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reassignedByUser(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String reassignmentError();

    String sourceHostname();

    @Nullable String sourceName();

    String sourceUserIdentifier();

    @Nullable String sourceUsername();

    GitLabImportSourceUserStatus status();
}
