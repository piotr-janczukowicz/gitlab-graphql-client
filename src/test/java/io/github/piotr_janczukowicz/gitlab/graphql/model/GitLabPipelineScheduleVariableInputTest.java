package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabPipelineScheduleVariableInputTest {

    private static GitLabPipelineScheduleVariableInputBuilder valid() {
        return GitLabPipelineScheduleVariableInputBuilder.builder(ModelCatalogFixtures.pipelineScheduleVariableInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("key", valid().key(null)),
                Arguments.of("value", valid().value(null)),
                Arguments.of("variableType", valid().variableType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabPipelineScheduleVariableInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPipelineScheduleVariableInput input = GitLabPipelineScheduleVariableInputBuilder.builder()
                .key("x")
                .value("x")
                .variableType(GitLabCiVariableType.ENV_VAR)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("key", "x"), entry("value", "x"), entry("variableType", "ENV_VAR"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPipelineScheduleVariableInput input = GitLabPipelineScheduleVariableInputBuilder.builder()
                .id("x")
                .key("x")
                .value("x")
                .variableType(GitLabCiVariableType.ENV_VAR)
                .destroy(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"),
                        entry("key", "x"),
                        entry("value", "x"),
                        entry("variableType", "ENV_VAR"),
                        entry("destroy", true));
    }
}
