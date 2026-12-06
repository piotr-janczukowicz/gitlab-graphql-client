package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabProjectComplianceRequirementStatusSelector {

    <R extends @Nullable Object> R complianceFramework(Function<GitLabComplianceFrameworkSelector, R> selection);

    <R extends @Nullable Object> R complianceRequirement(Function<GitLabComplianceRequirementSelector, R> selection);

    int failCount();

    String id();

    int notApplicableCount();

    int passCount();

    int pendingCount();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    Instant updatedAt();
}
