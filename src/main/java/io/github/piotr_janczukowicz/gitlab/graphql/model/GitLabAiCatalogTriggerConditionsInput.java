package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogTriggerConditionsInput(
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput mention,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput assign,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput assignReviewer,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput pipelineHooks,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput mergeRequestReady,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput mergeRequestCodeConflict,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput mergeRequest,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput workItem,
        @Nullable GitLabAiCatalogTriggerConditionsGroupInput commitToDefaultBranch,
        @Experimental @Nullable GitLabAiCatalogTriggerConditionsGroupInput scheduled) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("mention", mention, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value("assign", assign, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value("assignReviewer", assignReviewer, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value("pipelineHooks", pipelineHooks, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value("mergeRequestReady", mergeRequestReady, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value(
                        "mergeRequestCodeConflict",
                        mergeRequestCodeConflict,
                        GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value("mergeRequest", mergeRequest, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value("workItem", workItem, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value(
                        "commitToDefaultBranch",
                        commitToDefaultBranch,
                        GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .value("scheduled", scheduled, GitLabAiCatalogTriggerConditionsGroupInput::toVariable)
                .build();
    }
}
