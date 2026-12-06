package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabComplianceFrameworksNeedingAttentionSelector {

    <R extends @Nullable Object> R framework(Function<GitLabComplianceFrameworkSelector, R> selection);

    String id();

    int projectsCount();

    int requirementsCount();

    <R extends @Nullable Object> List<R> requirementsWithoutControls(
            Function<GitLabComplianceRequirementSelector, R> selection);
}
