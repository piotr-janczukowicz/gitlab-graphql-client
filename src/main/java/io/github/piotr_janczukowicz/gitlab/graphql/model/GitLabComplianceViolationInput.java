package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabComplianceViolationInput(
        @Nullable LocalDate mergedBefore,
        @Nullable LocalDate mergedAfter,
        @Nullable String targetBranch,
        @Nullable List<String> projectIds) {
    public GitLabComplianceViolationInput {
        projectIds = ListUtils.copy(projectIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("mergedBefore", mergedBefore, Object::toString)
                .value("mergedAfter", mergedAfter, Object::toString)
                .value("targetBranch", targetBranch)
                .value("projectIds", projectIds)
                .build();
    }
}
