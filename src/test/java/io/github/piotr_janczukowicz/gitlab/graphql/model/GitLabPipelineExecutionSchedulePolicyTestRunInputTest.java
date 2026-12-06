package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineExecutionSchedulePolicyTestRunInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPolicyIdIsNull() {
        final GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder builder =
                GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder.builder(
                                ModelCatalogFixtures.pipelineExecutionSchedulePolicyTestRunInput())
                        .policyId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("policyId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder builder =
                GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder.builder(
                                ModelCatalogFixtures.pipelineExecutionSchedulePolicyTestRunInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPipelineExecutionSchedulePolicyTestRunInput input =
                GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder.builder()
                        .policyId("x")
                        .projectPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("policyId", "x"), entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPipelineExecutionSchedulePolicyTestRunInput input =
                GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder.builder()
                        .clientMutationId("x")
                        .policyId("x")
                        .projectPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("policyId", "x"), entry("projectPath", "x"));
    }
}
