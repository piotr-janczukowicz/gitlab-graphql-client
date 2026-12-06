package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSecurityMetricsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> mttrOverTime(
            LocalDate startDate,
            LocalDate endDate,
            GitLabSecurityMetricsMttrOverTimeFilter filter,
            Function<GitLabMttrOverTimeBucketSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> mttrOverTime(
            LocalDate startDate, LocalDate endDate, Function<GitLabMttrOverTimeBucketSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R riskScore(
            GitLabSecurityMetricsRiskScoreFilter filter, Function<GitLabRiskScoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R riskScore(Function<GitLabRiskScoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> vulnerabilitiesByAge(
            GitLabSecurityMetricsVulnerabilitiesByAgeFilter filter,
            Function<GitLabVulnerabilitiesByAgeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> vulnerabilitiesByAge(
            Function<GitLabVulnerabilitiesByAgeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> vulnerabilitiesByIdentifier(
            GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter filter,
            Function<GitLabVulnerabilitiesByIdentifierSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> vulnerabilitiesByIdentifier(
            Function<GitLabVulnerabilitiesByIdentifierSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilitiesOverTime(
            LocalDate startDate,
            LocalDate endDate,
            Paging paging,
            GitLabSecurityMetricsVulnerabilitiesOverTimeFilter filter,
            Function<GitLabVulnerabilitiesOverTimeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilitiesOverTime(
            LocalDate startDate,
            LocalDate endDate,
            Paging paging,
            Function<GitLabVulnerabilitiesOverTimeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitiesPerSeverity(
            GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter filter,
            Function<GitLabVulnerabilitiesPerSeveritySelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitiesPerSeverity(
            Function<GitLabVulnerabilitiesPerSeveritySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> vulnerabilitiesResolvedBySource(
            LocalDate startDate,
            LocalDate endDate,
            Function<GitLabVulnerabilitiesResolvedBySourceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R vulnerabilityResolutionFunnel(
            LocalDate endDate, LocalDate startDate, Function<GitLabVulnerabilityResolutionFunnelSelector, R> selection);
}
