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
class GitLabPipelineCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabPipelineCreateInputBuilder builder = GitLabPipelineCreateInputBuilder.builder(
                        ModelCatalogFixtures.pipelineCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitLabPipelineCreateInputBuilder builder = GitLabPipelineCreateInputBuilder.builder(
                        ModelCatalogFixtures.pipelineCreateInput())
                .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPipelineCreateInput input = GitLabPipelineCreateInputBuilder.builder()
                .projectPath("x")
                .ref("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("ref", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPipelineCreateInput input = GitLabPipelineCreateInputBuilder.builder()
                .clientMutationId("x")
                .async(true)
                .projectPath("x")
                .ref("x")
                .variables(List.of(GitLabCiVariableInputBuilder.builder()
                        .key("x")
                        .value("x")
                        .build()))
                .inputs(List.of(GitLabCiInputsInputBuilder.builder()
                        .name("x")
                        .value(GitLabCiInputsValue.of("text"))
                        .build()))
                .mergeRequestIid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("async", true),
                        entry("projectPath", "x"),
                        entry("ref", "x"),
                        entry("variables", List.of(Map.ofEntries(entry("key", "x"), entry("value", "x")))),
                        entry(
                                "inputs",
                                List.of(Map.ofEntries(
                                        entry("name", "x"), entry("value", GitLabCiInputsValue.of("text"))))),
                        entry("mergeRequestIid", "x"));
    }
}
