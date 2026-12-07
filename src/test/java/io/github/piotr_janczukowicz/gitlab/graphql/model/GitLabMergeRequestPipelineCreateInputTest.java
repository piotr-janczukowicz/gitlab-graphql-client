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
class GitLabMergeRequestPipelineCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMergeRequestPipelineCreateInputBuilder builder =
                GitLabMergeRequestPipelineCreateInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestPipelineCreateInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIidIsNull() {
        final GitLabMergeRequestPipelineCreateInputBuilder builder =
                GitLabMergeRequestPipelineCreateInputBuilder.builder(
                                ModelCatalogFixtures.mergeRequestPipelineCreateInput())
                        .iid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestPipelineCreateInput input = GitLabMergeRequestPipelineCreateInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("iid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestPipelineCreateInput input = GitLabMergeRequestPipelineCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .variables(List.of(GitLabCiVariableInputBuilder.builder()
                        .key("x")
                        .value("x")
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
                        entry("iid", "x"),
                        entry("variables", List.of(Map.ofEntries(entry("key", "x"), entry("value", "x")))),
                        entry(
                                "inputs",
                                List.of(Map.ofEntries(
                                        entry("name", "x"), entry("value", GitLabCiInputsValue.of("text"))))));
    }
}
