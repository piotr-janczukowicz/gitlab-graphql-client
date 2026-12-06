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
class GitLabCreateTestCaseInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabCreateTestCaseInputBuilder builder = GitLabCreateTestCaseInputBuilder.builder(
                        ModelCatalogFixtures.createTestCaseInput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCreateTestCaseInputBuilder builder = GitLabCreateTestCaseInputBuilder.builder(
                        ModelCatalogFixtures.createTestCaseInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateTestCaseInput input = GitLabCreateTestCaseInputBuilder.builder()
                .title("x")
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("title", "x"), entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateTestCaseInput input = GitLabCreateTestCaseInputBuilder.builder()
                .clientMutationId("x")
                .title("x")
                .description("x")
                .labelIds(List.of("x"))
                .projectPath("x")
                .confidential(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("labelIds", List.of("x")),
                        entry("projectPath", "x"),
                        entry("confidential", true));
    }
}
