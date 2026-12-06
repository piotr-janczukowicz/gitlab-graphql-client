package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabComplianceViolationProjectInput(
        @Nullable LocalDate mergedBefore,
        @Nullable LocalDate mergedAfter,
        @Nullable String targetBranch) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("mergedBefore", mergedBefore, Object::toString)
                .value("mergedAfter", mergedAfter, Object::toString)
                .value("targetBranch", targetBranch)
                .build();
    }
}
