package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileSastFalsePositiveInput(
        @Experimental @Nullable GitLabVulnerabilitySeverity severityLevel,
        @Experimental @Nullable List<String> cweClasses,
        @Experimental @Nullable GitLabSecurityScanProfileRunMode runMode) {
    public GitLabSecurityScanProfileSastFalsePositiveInput {
        cweClasses = ListUtils.copy(cweClasses);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("severityLevel", severityLevel, GitLabVulnerabilitySeverity::value)
                .value("cweClasses", cweClasses)
                .value("runMode", runMode, GitLabSecurityScanProfileRunMode::value)
                .build();
    }
}
