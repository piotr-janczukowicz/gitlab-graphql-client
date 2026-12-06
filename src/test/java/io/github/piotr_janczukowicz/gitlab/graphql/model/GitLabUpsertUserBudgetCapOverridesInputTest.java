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
class GitLabUpsertUserBudgetCapOverridesInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOverridesIsNull() {
        final GitLabUpsertUserBudgetCapOverridesInputBuilder builder =
                GitLabUpsertUserBudgetCapOverridesInputBuilder.builder(
                                ModelCatalogFixtures.upsertUserBudgetCapOverridesInput())
                        .overrides(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("overrides");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpsertUserBudgetCapOverridesInput input = GitLabUpsertUserBudgetCapOverridesInputBuilder.builder()
                .overrides(List.of(
                        GitLabBudgetCapUserOverrideInputBuilder.builder().build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("overrides", List.of(Map.ofEntries())));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpsertUserBudgetCapOverridesInput input = GitLabUpsertUserBudgetCapOverridesInputBuilder.builder()
                .clientMutationId("x")
                .overrides(List.of(
                        GitLabBudgetCapUserOverrideInputBuilder.builder().build()))
                .namespacePath("x")
                .organizationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("overrides", List.of(Map.ofEntries())),
                        entry("namespacePath", "x"),
                        entry("organizationId", "x"));
    }
}
