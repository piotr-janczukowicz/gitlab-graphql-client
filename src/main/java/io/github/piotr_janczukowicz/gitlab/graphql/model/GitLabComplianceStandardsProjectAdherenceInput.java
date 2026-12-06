package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabComplianceStandardsProjectAdherenceInput(
        @Nullable GitLabComplianceStandardsAdherenceCheckName checkName,
        @Nullable GitLabComplianceStandardsAdherenceStandard standard) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("checkName", checkName, GitLabComplianceStandardsAdherenceCheckName::value)
                .value("standard", standard, GitLabComplianceStandardsAdherenceStandard::value)
                .build();
    }
}
