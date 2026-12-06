package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabVulnerabilitiesPerSeveritySelector {

    <R extends @Nullable Object> @Nullable R critical(Function<GitLabVulnerabilitySeverityCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R high(Function<GitLabVulnerabilitySeverityCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R info(Function<GitLabVulnerabilitySeverityCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R low(Function<GitLabVulnerabilitySeverityCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R medium(Function<GitLabVulnerabilitySeverityCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R unknown(Function<GitLabVulnerabilitySeverityCountSelector, R> selection);
}
