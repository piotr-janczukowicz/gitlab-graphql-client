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
class GitLabCiVariablesSecretsMigrationStartWithDuoInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder builder =
                GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder.builder(
                                ModelCatalogFixtures.ciVariablesSecretsMigrationStartWithDuoInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenVariablesIsNull() {
        final GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder builder =
                GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder.builder(
                                ModelCatalogFixtures.ciVariablesSecretsMigrationStartWithDuoInput())
                        .variables(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("variables");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCiVariablesSecretsMigrationStartWithDuoInput input =
                GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder.builder()
                        .projectPath("x")
                        .variables(List.of(GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder()
                                .variableId("x")
                                .secretName("x")
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("variables", List.of(Map.ofEntries(entry("variableId", "x"), entry("secretName", "x")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCiVariablesSecretsMigrationStartWithDuoInput input =
                GitLabCiVariablesSecretsMigrationStartWithDuoInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .variables(List.of(GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder()
                                .variableId("x")
                                .secretName("x")
                                .build()))
                        .retryItemIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("variables", List.of(Map.ofEntries(entry("variableId", "x"), entry("secretName", "x")))),
                        entry("retryItemIds", List.of("x")));
    }
}
