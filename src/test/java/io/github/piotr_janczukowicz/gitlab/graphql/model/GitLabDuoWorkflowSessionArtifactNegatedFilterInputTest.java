package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowSessionArtifactNegatedFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDuoWorkflowSessionArtifactNegatedFilterInput input =
                GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder.builder()
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDuoWorkflowSessionArtifactNegatedFilterInput input =
                GitLabDuoWorkflowSessionArtifactNegatedFilterInputBuilder.builder()
                        .workflowDefinition("x")
                        .projectPath("x")
                        .triggeredByUserId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("workflowDefinition", "x"), entry("projectPath", "x"), entry("triggeredByUserId", "x"));
    }
}
