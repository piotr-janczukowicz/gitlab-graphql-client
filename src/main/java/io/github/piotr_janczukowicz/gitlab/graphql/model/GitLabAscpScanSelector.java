package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAscpScanSelector {

    @Nullable String baseCommitSha();

    <R extends @Nullable Object> @Nullable R baseScan(Function<GitLabAscpScanSelector, R> selection);

    String commitSha();

    Instant createdAt();

    String id();

    int scanSequence();

    GitLabAscpScanType scanType();

    Instant updatedAt();
}
