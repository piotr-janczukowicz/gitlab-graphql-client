package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateTerraformStateProtectionRuleInput(
        @Nullable String clientMutationId,
        String id,
        @Experimental @Nullable String stateName,
        @Experimental @Nullable GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite,
        @Experimental @Nullable GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom) {
    public GitLabUpdateTerraformStateProtectionRuleInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("stateName", stateName)
                .value(
                        "minimumAccessLevelForWrite",
                        minimumAccessLevelForWrite,
                        GitLabTerraformStateProtectionRuleAccessLevel::value)
                .value("allowedFrom", allowedFrom, GitLabTerraformStateProtectionRuleAllowedFrom::value)
                .build();
    }
}
