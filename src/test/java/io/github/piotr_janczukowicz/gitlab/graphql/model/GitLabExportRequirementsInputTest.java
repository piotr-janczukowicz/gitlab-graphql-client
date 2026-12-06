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
class GitLabExportRequirementsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabExportRequirementsInputBuilder builder = GitLabExportRequirementsInputBuilder.builder(
                        ModelCatalogFixtures.exportRequirementsInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabExportRequirementsInput input =
                GitLabExportRequirementsInputBuilder.builder().projectPath("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabExportRequirementsInput input = GitLabExportRequirementsInputBuilder.builder()
                .clientMutationId("x")
                .sort(GitLabSort.UPDATED_DESC)
                .state(GitLabRequirementState.OPENED)
                .search("x")
                .authorUsername(List.of("x"))
                .projectPath("x")
                .selectedFields(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("sort", "UPDATED_DESC"),
                        entry("state", "OPENED"),
                        entry("search", "x"),
                        entry("authorUsername", List.of("x")),
                        entry("projectPath", "x"),
                        entry("selectedFields", List.of("x")));
    }
}
