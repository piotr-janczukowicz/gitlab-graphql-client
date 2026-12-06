package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGovernPolicyCreateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable List<GitLabJson> actions,
        @Nullable GitLabJson policyScope,
        @Nullable String scopeRego,
        @Nullable String mode,
        @Nullable String lifecycleState,
        @Nullable String organizationId,
        @Nullable String groupPath,
        String name,
        String triggerType,
        List<GitLabJson> rules) {
    public GitLabGovernPolicyCreateInput {
        actions = ListUtils.copy(actions);
        requireNonNull(name, "name");
        requireNonNull(triggerType, "triggerType");
        rules = ListUtils.copyOf(rules, "rules");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("actions", actions)
                .value("policyScope", policyScope)
                .value("scopeRego", scopeRego)
                .value("mode", mode)
                .value("lifecycleState", lifecycleState)
                .value("organizationId", organizationId)
                .value("groupPath", groupPath)
                .value("name", name)
                .value("triggerType", triggerType)
                .value("rules", rules)
                .build();
    }
}
