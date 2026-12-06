package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAscpSecurityGuidelineInput(
        String name,
        String operation,
        @Nullable String legitimateUse,
        @Nullable String securityBoundary,
        @Nullable String businessContext,
        @Nullable GitLabAscpSeverity severityIfViolated) {
    public GitLabAscpSecurityGuidelineInput {
        requireNonNull(name, "name");
        requireNonNull(operation, "operation");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("operation", operation)
                .value("legitimateUse", legitimateUse)
                .value("securityBoundary", securityBoundary)
                .value("businessContext", businessContext)
                .value("severityIfViolated", severityIfViolated, GitLabAscpSeverity::value)
                .build();
    }
}
