package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabCiVariableInputBuilder builder = GitLabCiVariableInputBuilder.builder(
                        ModelCatalogFixtures.ciVariableInput())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabCiVariableInputBuilder builder = GitLabCiVariableInputBuilder.builder(
                        ModelCatalogFixtures.ciVariableInput())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCiVariableInput input =
                GitLabCiVariableInputBuilder.builder().key("x").value("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("key", "x"), entry("value", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCiVariableInput input = GitLabCiVariableInputBuilder.builder()
                .key("x")
                .value("x")
                .variableType(GitLabCiVariableType.ENV_VAR)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("key", "x"), entry("value", "x"), entry("variableType", "ENV_VAR"));
    }
}
