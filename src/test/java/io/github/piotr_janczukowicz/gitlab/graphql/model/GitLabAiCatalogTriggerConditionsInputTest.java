package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogTriggerConditionsInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogTriggerConditionsInput input =
                GitLabAiCatalogTriggerConditionsInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogTriggerConditionsInput input = GitLabAiCatalogTriggerConditionsInputBuilder.builder()
                .mention(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .assign(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .assignReviewer(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .pipelineHooks(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .mergeRequestReady(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .mergeRequestCodeConflict(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .mergeRequest(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .workItem(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .commitToDefaultBranch(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .scheduled(GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("mention", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("assign", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("assignReviewer", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("pipelineHooks", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("mergeRequestReady", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("mergeRequestCodeConflict", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("mergeRequest", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("workItem", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("commitToDefaultBranch", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))),
                        entry("scheduled", Map.ofEntries(entry("rules", List.of(Map.ofEntries())))));
    }
}
