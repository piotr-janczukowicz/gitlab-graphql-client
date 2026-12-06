package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogTriggerConditionsGroupInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRulesIsNull() {
        final GitLabAiCatalogTriggerConditionsGroupInputBuilder builder =
                GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogTriggerConditionsGroupInput())
                        .rules(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("rules");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogTriggerConditionsGroupInput input =
                GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("rules", List.of(Map.ofEntries())));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogTriggerConditionsGroupInput input =
                GitLabAiCatalogTriggerConditionsGroupInputBuilder.builder()
                        .match(GitLabAiCatalogTriggerConditionsMatch.ALL)
                        .rules(List.of(GitLabAiCatalogTriggerConditionsRuleItemInputBuilder.builder()
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("match", "ALL"), entry("rules", List.of(Map.ofEntries())));
    }
}
