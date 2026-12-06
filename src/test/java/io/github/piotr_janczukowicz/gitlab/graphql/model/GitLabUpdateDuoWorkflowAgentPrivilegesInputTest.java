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
class GitLabUpdateDuoWorkflowAgentPrivilegesInputTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowIdIsNull() {
        final GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder builder =
                GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder.builder(
                                ModelCatalogFixtures.updateDuoWorkflowAgentPrivilegesInput())
                        .workflowId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflowId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateDuoWorkflowAgentPrivilegesInput input =
                GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder.builder()
                        .workflowId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("workflowId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateDuoWorkflowAgentPrivilegesInput input =
                GitLabUpdateDuoWorkflowAgentPrivilegesInputBuilder.builder()
                        .clientMutationId("x")
                        .workflowId("x")
                        .agentPrivileges(List.of(1))
                        .preApprovedAgentPrivileges(List.of(1))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("workflowId", "x"),
                        entry("agentPrivileges", List.of(1)),
                        entry("preApprovedAgentPrivileges", List.of(1)));
    }
}
