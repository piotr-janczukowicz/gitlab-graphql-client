package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiCatalogTriggerConditionsGroupInputBuilder {

    private GitLabAiCatalogTriggerConditionsMatch match;
    private List<GitLabAiCatalogTriggerConditionsRuleItemInput> rules;

    private GitLabAiCatalogTriggerConditionsGroupInputBuilder() {}

    public static GitLabAiCatalogTriggerConditionsGroupInputBuilder builder() {
        return new GitLabAiCatalogTriggerConditionsGroupInputBuilder();
    }

    public static GitLabAiCatalogTriggerConditionsGroupInputBuilder builder(final GitLabAiCatalogTriggerConditionsGroupInput from) {
        return new GitLabAiCatalogTriggerConditionsGroupInputBuilder()
                .match(from.match())
                .rules(from.rules());
    }

    public GitLabAiCatalogTriggerConditionsGroupInputBuilder match(final GitLabAiCatalogTriggerConditionsMatch match) {
        this.match = match;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsGroupInputBuilder rules(final List<GitLabAiCatalogTriggerConditionsRuleItemInput> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabAiCatalogTriggerConditionsGroupInput build() {
        return new GitLabAiCatalogTriggerConditionsGroupInput(match, rules);
    }
}
