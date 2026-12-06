package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabComparedSecurityReportFindingSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean aiResolutionEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabVulnerabilitySeverity autoSeverityOverride();

    @Nullable String description();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> details(Function<GitLabVulnerabilityDetailSelector, R> selection);

    @Nullable String foundByPipelineIid();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> identifiers(Function<GitLabVulnerabilityIdentifierSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R location(Function<GitLabVulnerabilityLocationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean matchesAutoDismissPolicy();

    <R extends @Nullable Object> @Nullable R scanner(
            Function<GitLabComparedSecurityReportScannerSelector, R> selection);

    @Nullable GitLabVulnerabilitySeverity severity();

    @Nullable GitLabVulnerabilityState state();

    @Nullable String title();

    boolean unverified();

    @Nullable String uuid();
}
