package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateDuoWorkflowToolCallApprovalsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowIdIsNull() {
        final GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder builder =
                GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder.builder(
                                ModelCatalogFixtures.updateDuoWorkflowToolCallApprovalsInput())
                        .workflowId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflowId");
    }

    @Test
    void constructor_shouldRefuseNull_whenToolNameIsNull() {
        final GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder builder =
                GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder.builder(
                                ModelCatalogFixtures.updateDuoWorkflowToolCallApprovalsInput())
                        .toolName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("toolName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateDuoWorkflowToolCallApprovalsInput input =
                GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder.builder()
                        .workflowId("x")
                        .toolName("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("workflowId", "x"), entry("toolName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateDuoWorkflowToolCallApprovalsInput input =
                GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder.builder()
                        .clientMutationId("x")
                        .workflowId("x")
                        .toolName("x")
                        .toolCallArgs(GitLabJson.of("text"))
                        .pattern("x")
                        .approvalSource(GitLabDuoWorkflowToolCallApprovalSource.USER_EXPLICIT)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("workflowId", "x"),
                        entry("toolName", "x"),
                        entry("toolCallArgs", GitLabJson.of("text")),
                        entry("pattern", "x"),
                        entry("approvalSource", "USER_EXPLICIT"));
    }
}
