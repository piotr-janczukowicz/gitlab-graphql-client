package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiCatalogTriggerConditionsRuleItemInputBuilder {

    private String field;
    private GitLabAiCatalogTriggerConditionsOperator operator;
    private GitLabJson value;
    private GitLabAiCatalogTriggerConditionsMatch match;
    private List<GitLabAiCatalogTriggerConditionsRuleItemInput> rules;

    private GitLabAiCatalogTriggerConditionsRuleItemInputBuilder() {}

    public static GitLabAiCatalogTriggerConditionsRuleItemInputBuilder builder() {
        return new GitLabAiCatalogTriggerConditionsRuleItemInputBuilder();
    }

    public static GitLabAiCatalogTriggerConditionsRuleItemInputBuilder builder(final GitLabAiCatalogTriggerConditionsRuleItemInput from) {
        return new GitLabAiCatalogTriggerConditionsRuleItemInputBuilder()
                .field(from.field())
                .operator(from.operator())
                .value(from.value())
                .match(from.match())
                .rules(from.rules());
    }

    public GitLabAiCatalogTriggerConditionsRuleItemInputBuilder field(final String field) {
        this.field = field;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsRuleItemInputBuilder operator(final GitLabAiCatalogTriggerConditionsOperator operator) {
        this.operator = operator;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsRuleItemInputBuilder value(final GitLabJson value) {
        this.value = value;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsRuleItemInputBuilder match(final GitLabAiCatalogTriggerConditionsMatch match) {
        this.match = match;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsRuleItemInputBuilder rules(final List<GitLabAiCatalogTriggerConditionsRuleItemInput> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsRuleItemInput build() {
        return new GitLabAiCatalogTriggerConditionsRuleItemInput(field, operator, value, match, rules);
    }
}
