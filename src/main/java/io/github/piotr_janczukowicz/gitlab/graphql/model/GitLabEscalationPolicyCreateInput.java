package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabEscalationPolicyCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String name,
        @Nullable String description,
        List<GitLabEscalationRuleInput> rules) {
    public GitLabEscalationPolicyCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(name, "name");
        rules = ListUtils.copyOf(rules, "rules");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("name", name)
                .value("description", description)
                .values("rules", rules, GitLabEscalationRuleInput::toVariable)
                .build();
    }
}
