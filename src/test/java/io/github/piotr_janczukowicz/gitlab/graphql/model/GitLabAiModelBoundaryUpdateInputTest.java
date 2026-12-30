package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundaryUpdateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiModelBoundaryUpdateInput input =
                GitLabAiModelBoundaryUpdateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiModelBoundaryUpdateInput input = GitLabAiModelBoundaryUpdateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .instance(true)
                .excludedDeveloperCountries(List.of("x"))
                .blockedFamilies(List.of("x"))
                .blockedProviders(List.of("x"))
                .blockedModels(List.of(GitLabAiModelBoundaryBlockedModelInputBuilder.builder()
                        .baseModel("x")
                        .reason(GitLabAiModelBoundaryBlockReason.COST)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("instance", true),
                        entry("excludedDeveloperCountries", List.of("x")),
                        entry("blockedFamilies", List.of("x")),
                        entry("blockedProviders", List.of("x")),
                        entry(
                                "blockedModels",
                                List.of(Map.ofEntries(entry("baseModel", "x"), entry("reason", "COST")))));
    }
}
