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
class GitLabPipelineScheduleUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabPipelineScheduleUpdateInputBuilder builder = GitLabPipelineScheduleUpdateInputBuilder.builder(
                        ModelCatalogFixtures.pipelineScheduleUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPipelineScheduleUpdateInput input =
                GitLabPipelineScheduleUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPipelineScheduleUpdateInput input = GitLabPipelineScheduleUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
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
                        entry("id", "x"),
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
