package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectComplianceViolationFilterInput(
        @Nullable String projectId,
        @Nullable String controlId,
        @Nullable List<GitLabComplianceViolationStatus> status,
        @Nullable LocalDate createdBefore,
        @Nullable LocalDate createdAfter) {
    public GitLabProjectComplianceViolationFilterInput {
        status = ListUtils.copy(status);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("projectId", projectId)
                .value("controlId", controlId)
                .values("status", status, GitLabComplianceViolationStatus::value)
                .value("createdBefore", createdBefore, Object::toString)
                .value("createdAfter", createdAfter, Object::toString)
                .build();
    }
}
