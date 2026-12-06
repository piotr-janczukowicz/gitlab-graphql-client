package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogTriggerConditionsRuleItemInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogTriggerConditionsRuleItemInput input =
                GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogTriggerConditionsRuleItemInput input =
                GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                        .field("x")
                        .operator(GitLabAiCatalogTriggerConditionsOperator.EQ)
                        .value(GitLabJson.of("text"))
                        .match(GitLabAiCatalogTriggerConditionsMatch.ALL)
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("field", "x"),
                        entry("operator", "EQ"),
                        entry("value", GitLabJson.of("text")),
                        entry("match", "ALL"),
                        entry("rules", List.of(Map.ofEntries())));
    }
}
