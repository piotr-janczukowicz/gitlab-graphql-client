package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileTriggerInput(
        GitLabScanProfileTriggerType triggerType,
        @Experimental @Nullable GitLabSecurityScanProfileConfigurationInput configuration) {
    public GitLabSecurityScanProfileTriggerInput {
        requireNonNull(triggerType, "triggerType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("triggerType", triggerType, GitLabScanProfileTriggerType::value)
                .value("configuration", configuration, GitLabSecurityScanProfileConfigurationInput::toVariable)
                .build();
    }
}
