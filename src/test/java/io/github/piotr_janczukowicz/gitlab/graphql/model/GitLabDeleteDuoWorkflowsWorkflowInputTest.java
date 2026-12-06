package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeleteDuoWorkflowsWorkflowInputTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowIdIsNull() {
        final GitLabDeleteDuoWorkflowsWorkflowInputBuilder builder =
                GitLabDeleteDuoWorkflowsWorkflowInputBuilder.builder(
                                ModelCatalogFixtures.deleteDuoWorkflowsWorkflowInput())
                        .workflowId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflowId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDeleteDuoWorkflowsWorkflowInput input = GitLabDeleteDuoWorkflowsWorkflowInputBuilder.builder()
                .workflowId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("workflowId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDeleteDuoWorkflowsWorkflowInput input = GitLabDeleteDuoWorkflowsWorkflowInputBuilder.builder()
                .clientMutationId("x")
                .workflowId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("workflowId", "x"));
    }
}
