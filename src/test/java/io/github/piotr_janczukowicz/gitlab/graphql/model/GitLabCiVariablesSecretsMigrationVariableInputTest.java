package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablesSecretsMigrationVariableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenVariableIdIsNull() {
        final GitLabCiVariablesSecretsMigrationVariableInputBuilder builder =
                GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder(
                                ModelCatalogFixtures.ciVariablesSecretsMigrationVariableInput())
                        .variableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("variableId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSecretNameIsNull() {
        final GitLabCiVariablesSecretsMigrationVariableInputBuilder builder =
                GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder(
                                ModelCatalogFixtures.ciVariablesSecretsMigrationVariableInput())
                        .secretName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("secretName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCiVariablesSecretsMigrationVariableInput input =
                GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder()
                        .variableId("x")
                        .secretName("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("variableId", "x"), entry("secretName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCiVariablesSecretsMigrationVariableInput input =
                GitLabCiVariablesSecretsMigrationVariableInputBuilder.builder()
                        .variableId("x")
                        .secretName("x")
                        .branch("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("variableId", "x"), entry("secretName", "x"), entry("branch", "x"));
    }
}
