package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGovernPolicyUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable List<GitLabJson> actions,
        @Nullable GitLabJson policyScope,
        @Nullable String scopeRego,
        @Nullable String mode,
        @Nullable String lifecycleState,
        @Nullable String organizationId,
        @Nullable String groupPath,
        Integer policyId,
        @Nullable String name,
        @Nullable String triggerType,
        @Nullable List<GitLabJson> rules) {
    public GitLabGovernPolicyUpdateInput {
        actions = ListUtils.copy(actions);
        requireNonNull(policyId, "policyId");
        rules = ListUtils.copy(rules);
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
                .value("policyId", policyId)
                .value("name", name)
                .value("triggerType", triggerType)
                .value("rules", rules)
                .build();
    }
}
