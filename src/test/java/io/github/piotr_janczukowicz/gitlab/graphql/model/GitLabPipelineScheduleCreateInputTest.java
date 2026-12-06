package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabPipelineScheduleCreateInputTest {

    private static GitLabPipelineScheduleCreateInputBuilder valid() {
        return GitLabPipelineScheduleCreateInputBuilder.builder(ModelCatalogFixtures.pipelineScheduleCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("cron", valid().cron(null)),
                Arguments.of("ref", valid().ref(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabPipelineScheduleCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPipelineScheduleCreateInput input = GitLabPipelineScheduleCreateInputBuilder.builder()
                .projectPath("x")
                .description("x")
                .cron("x")
                .ref("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"), entry("description", "x"), entry("cron", "x"), entry("ref", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPipelineScheduleCreateInput input = GitLabPipelineScheduleCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .description("x")
                .cron("x")
                .cronTimezone("x")
                .ref("x")
                .active(true)
                .variables(List.of(GitLabPipelineScheduleVariableInputBuilder.builder()
                        .key("x")
                        .value("x")
                        .variableType(GitLabCiVariableType.ENV_VAR)
                        .build()))
                .inputs(List.of(GitLabCiInputsInputBuilder.builder()
                        .name("x")
                        .value(GitLabCiInputsValue.of("text"))
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("description", "x"),
                        entry("cron", "x"),
                        entry("cronTimezone", "x"),
                        entry("ref", "x"),
                        entry("active", true),
                        entry(
                                "variables",
                                List.of(Map.ofEntries(
                                        entry("key", "x"), entry("value", "x"), entry("variableType", "ENV_VAR")))),
                        entry(
                                "inputs",
                                List.of(Map.ofEntries(
                                        entry("name", "x"), entry("value", GitLabCiInputsValue.of("text"))))));
    }
}
