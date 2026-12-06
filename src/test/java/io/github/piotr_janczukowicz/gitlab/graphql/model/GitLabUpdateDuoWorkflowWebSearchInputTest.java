package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateDuoWorkflowWebSearchInputTest {

    @Test
    void constructor_shouldRefuseNull_whenWorkflowIdIsNull() {
        final GitLabUpdateDuoWorkflowWebSearchInputBuilder builder =
                GitLabUpdateDuoWorkflowWebSearchInputBuilder.builder(
                                ModelCatalogFixtures.updateDuoWorkflowWebSearchInput())
                        .workflowId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("workflowId");
    }

    @Test
    void constructor_shouldRefuseNull_whenWebSearchEnabledIsNull() {
        final GitLabUpdateDuoWorkflowWebSearchInputBuilder builder =
                GitLabUpdateDuoWorkflowWebSearchInputBuilder.builder(
                                ModelCatalogFixtures.updateDuoWorkflowWebSearchInput())
                        .webSearchEnabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("webSearchEnabled");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateDuoWorkflowWebSearchInput input = GitLabUpdateDuoWorkflowWebSearchInputBuilder.builder()
                .workflowId("x")
                .webSearchEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("workflowId", "x"), entry("webSearchEnabled", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateDuoWorkflowWebSearchInput input = GitLabUpdateDuoWorkflowWebSearchInputBuilder.builder()
                .clientMutationId("x")
                .workflowId("x")
                .webSearchEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("workflowId", "x"), entry("webSearchEnabled", true));
    }
}
