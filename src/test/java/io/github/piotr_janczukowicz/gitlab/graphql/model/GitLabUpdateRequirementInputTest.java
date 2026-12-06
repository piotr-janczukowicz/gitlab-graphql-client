package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateRequirementInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabUpdateRequirementInputBuilder builder = GitLabUpdateRequirementInputBuilder.builder(
                        ModelCatalogFixtures.updateRequirementInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateRequirementInput input =
                GitLabUpdateRequirementInputBuilder.builder().projectPath("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateRequirementInput input = GitLabUpdateRequirementInputBuilder.builder()
                .clientMutationId("x")
                .title("x")
                .description("x")
                .projectPath("x")
                .state(GitLabRequirementState.OPENED)
                .iid("x")
                .workItemIid("x")
                .lastTestReportState(GitLabTestReportState.PASSED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("projectPath", "x"),
                        entry("state", "OPENED"),
                        entry("iid", "x"),
                        entry("workItemIid", "x"),
                        entry("lastTestReportState", "PASSED"));
    }
}
