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
class GitLabAiCatalogItemConsumerUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiCatalogItemConsumerUpdateInputBuilder builder =
                GitLabAiCatalogItemConsumerUpdateInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogItemConsumerUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogItemConsumerUpdateInput input =
                GitLabAiCatalogItemConsumerUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogItemConsumerUpdateInput input = GitLabAiCatalogItemConsumerUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .pinnedVersionPrefix("x")
                .pinnedVersion("x")
                .serviceAccountId("x")
                .triggerTypes(List.of("x"))
                .variables(List.of(GitLabAiCatalogItemConsumerVariableInputBuilder.builder()
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("pinnedVersionPrefix", "x"),
                        entry("pinnedVersion", "x"),
                        entry("serviceAccountId", "x"),
                        entry("triggerTypes", List.of("x")),
                        entry("variables", List.of(Map.ofEntries())));
    }
}
