package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogTriggerConditionsRuleItemInput(
        @Nullable String field,
        @Nullable GitLabAiCatalogTriggerConditionsOperator operator,
        @Nullable GitLabJson value,
        @Nullable GitLabAiCatalogTriggerConditionsMatch match,
        @Nullable List<GitLabAiCatalogTriggerConditionsRuleItemInput> rules) {
    public GitLabAiCatalogTriggerConditionsRuleItemInput {
        rules = ListUtils.copy(rules);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("field", field)
                .value("operator", operator, GitLabAiCatalogTriggerConditionsOperator::value)
                .value("value", value)
                .value("match", match, GitLabAiCatalogTriggerConditionsMatch::value)
                .values("rules", rules, GitLabAiCatalogTriggerConditionsRuleItemInput::toVariable)
                .build();
    }
}
