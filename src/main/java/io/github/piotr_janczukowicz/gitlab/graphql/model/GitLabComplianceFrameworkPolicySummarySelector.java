package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComplianceFrameworkPolicySummarySelector {

    boolean hasActiveProjects();

    String name();

    <R extends @Nullable Object> @Nullable R source(Function<GitLabSecurityPolicySourceSelector, R> selection);

    @Nullable String type();
}
