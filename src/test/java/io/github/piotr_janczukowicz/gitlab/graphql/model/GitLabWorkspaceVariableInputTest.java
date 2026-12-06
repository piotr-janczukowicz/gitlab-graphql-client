package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkspaceVariableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabWorkspaceVariableInputBuilder builder = GitLabWorkspaceVariableInputBuilder.builder(
                        ModelCatalogFixtures.workspaceVariableInput())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabWorkspaceVariableInputBuilder builder = GitLabWorkspaceVariableInputBuilder.builder(
                        ModelCatalogFixtures.workspaceVariableInput())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkspaceVariableInput input = GitLabWorkspaceVariableInputBuilder.builder()
                .key("x")
                .value("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("key", "x"), entry("value", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkspaceVariableInput input = GitLabWorkspaceVariableInputBuilder.builder()
                .key("x")
                .type(GitLabWorkspaceVariableInputType.ENVIRONMENT)
                .value("x")
                .variableType(GitLabWorkspaceVariableType.ENVIRONMENT)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("key", "x"),
                        entry("type", "ENVIRONMENT"),
                        entry("value", "x"),
                        entry("variableType", "ENVIRONMENT"));
    }
}
