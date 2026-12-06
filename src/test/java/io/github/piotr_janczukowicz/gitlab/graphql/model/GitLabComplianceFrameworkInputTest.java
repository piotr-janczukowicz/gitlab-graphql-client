package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceFrameworkInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabComplianceFrameworkInput input =
                GitLabComplianceFrameworkInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceFrameworkInput input = GitLabComplianceFrameworkInputBuilder.builder()
                .name("x")
                .description("x")
                .color("x")
                .isDefault(true)
                .pipelineConfigurationFullPath("x")
                .projects(GitLabComplianceFrameworkProjectInputBuilder.builder()
                        .addProjects(List.of(1))
                        .removeProjects(List.of(1))
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("color", "x"),
                        entry("default", true),
                        entry("pipelineConfigurationFullPath", "x"),
                        entry(
                                "projects",
                                Map.ofEntries(entry("addProjects", List.of(1)), entry("removeProjects", List.of(1)))));
    }
}
