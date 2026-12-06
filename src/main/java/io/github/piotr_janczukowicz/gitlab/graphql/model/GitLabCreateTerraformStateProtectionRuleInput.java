package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateTerraformStateProtectionRuleInput(
        @Nullable String clientMutationId,
        String projectPath,
        String stateName,
        GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite,
        @Experimental @Nullable GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom) {
    public GitLabCreateTerraformStateProtectionRuleInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(stateName, "stateName");
        requireNonNull(minimumAccessLevelForWrite, "minimumAccessLevelForWrite");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("stateName", stateName)
                .value(
                        "minimumAccessLevelForWrite",
                        minimumAccessLevelForWrite,
                        GitLabTerraformStateProtectionRuleAccessLevel::value)
                .value("allowedFrom", allowedFrom, GitLabTerraformStateProtectionRuleAllowedFrom::value)
                .build();
    }
}
