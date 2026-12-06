package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabComparedSecurityReportSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> added(Function<GitLabComparedSecurityReportFindingSelector, R> selection);

    @Nullable Instant baseReportCreatedAt();

    @Nullable Boolean baseReportOutOfDate();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> fixed(Function<GitLabComparedSecurityReportFindingSelector, R> selection);

    @Nullable Instant headReportCreatedAt();
}
