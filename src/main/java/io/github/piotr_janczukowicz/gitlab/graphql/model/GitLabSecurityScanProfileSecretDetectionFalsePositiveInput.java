package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileSecretDetectionFalsePositiveInput(
        @Experimental @Nullable GitLabVulnerabilitySeverity severityLevel,
        @Experimental @Nullable GitLabSecurityScanProfileRunMode runMode) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("severityLevel", severityLevel, GitLabVulnerabilitySeverity::value)
                .value("runMode", runMode, GitLabSecurityScanProfileRunMode::value)
                .build();
    }
}
