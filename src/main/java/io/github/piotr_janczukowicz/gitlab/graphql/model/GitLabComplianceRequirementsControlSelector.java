package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComplianceRequirementsControlSelector {

    <R extends @Nullable Object> @Nullable R complianceRequirement(
            Function<GitLabComplianceRequirementSelector, R> selection);

    String controlType();

    @Nullable String expression();

    @Nullable String externalControlName();

    @Nullable String externalUrl();

    String id();

    String name();

    boolean pingEnabled();
}
