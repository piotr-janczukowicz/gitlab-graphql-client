package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabComplianceStandardsAdherenceInput(
        @Nullable GitLabComplianceStandardsAdherenceCheckName checkName,
        @Nullable GitLabComplianceStandardsAdherenceStandard standard,
        @Nullable List<String> projectIds) {
    public GitLabComplianceStandardsAdherenceInput {
        projectIds = ListUtils.copy(projectIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("checkName", checkName, GitLabComplianceStandardsAdherenceCheckName::value)
                .value("standard", standard, GitLabComplianceStandardsAdherenceStandard::value)
                .value("projectIds", projectIds)
                .build();
    }
}
