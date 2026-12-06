package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDependencyAggregationSelector {

    <R extends @Nullable Object> @Nullable R componentVersion(Function<GitLabComponentVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyPaths(
            GitLabDependencyAggregationDependencyPathsFilter filter,
            Function<GitLabDependencyPathPageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R dependencyPaths(Function<GitLabDependencyPathPageSelector, R> selection);

    String id();

    <R extends @Nullable Object> List<R> licenses(Function<GitLabLicenseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R location(Function<GitLabLocationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean malware();

    String name();

    int occurrenceCount();

    @Nullable GitLabPackageManager packager();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer projectCount();

    @Nullable GitLabReachabilityType reachability();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.1")
    @Nullable String version();

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging, Function<GitLabVulnerabilitySelector, R> selection);

    int vulnerabilityCount();
}
