package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiProjectMemoryDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabAiProjectMemoryDeleteInputBuilder builder = GitLabAiProjectMemoryDeleteInputBuilder.builder(
                        ModelCatalogFixtures.aiProjectMemoryDeleteInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiProjectMemoryDeleteInputBuilder builder = GitLabAiProjectMemoryDeleteInputBuilder.builder(
                        ModelCatalogFixtures.aiProjectMemoryDeleteInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiProjectMemoryDeleteInput input = GitLabAiProjectMemoryDeleteInputBuilder.builder()
                .projectPath("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiProjectMemoryDeleteInput input = GitLabAiProjectMemoryDeleteInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectPath", "x"), entry("id", "x"));
    }
}
