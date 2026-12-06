package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabProjectComplianceControlStatusTypeSelector {

    <R extends @Nullable Object> R complianceRequirementsControl(
            Function<GitLabComplianceRequirementsControlSelector, R> selection);

    String id();

    GitLabProjectComplianceControlStatus status();

    Instant updatedAt();
}
