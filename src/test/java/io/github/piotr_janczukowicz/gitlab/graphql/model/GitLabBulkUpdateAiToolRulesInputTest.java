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
class GitLabBulkUpdateAiToolRulesInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabBulkUpdateAiToolRulesInputBuilder builder = GitLabBulkUpdateAiToolRulesInputBuilder.builder(
                        ModelCatalogFixtures.bulkUpdateAiToolRulesInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenToolRulesIsNull() {
        final GitLabBulkUpdateAiToolRulesInputBuilder builder = GitLabBulkUpdateAiToolRulesInputBuilder.builder(
                        ModelCatalogFixtures.bulkUpdateAiToolRulesInput())
                .toolRules(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("toolRules");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBulkUpdateAiToolRulesInput input = GitLabBulkUpdateAiToolRulesInputBuilder.builder()
                .fullPath("x")
                .toolRules(List.of(
                        GitLabBulkToolRuleInputBuilder.builder().toolId("x").build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fullPath", "x"), entry("toolRules", List.of(Map.ofEntries(entry("toolId", "x")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBulkUpdateAiToolRulesInput input = GitLabBulkUpdateAiToolRulesInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .projectPath("x")
                .toolRules(List.of(
                        GitLabBulkToolRuleInputBuilder.builder().toolId("x").build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("projectPath", "x"),
                        entry("toolRules", List.of(Map.ofEntries(entry("toolId", "x")))));
    }
}
