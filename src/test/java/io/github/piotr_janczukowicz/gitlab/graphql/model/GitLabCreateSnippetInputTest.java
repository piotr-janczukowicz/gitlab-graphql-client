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
class GitLabCreateSnippetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabCreateSnippetInputBuilder builder = GitLabCreateSnippetInputBuilder.builder(
                        ModelCatalogFixtures.createSnippetInput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenVisibilityLevelIsNull() {
        final GitLabCreateSnippetInputBuilder builder = GitLabCreateSnippetInputBuilder.builder(
                        ModelCatalogFixtures.createSnippetInput())
                .visibilityLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("visibilityLevel");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateSnippetInput input = GitLabCreateSnippetInputBuilder.builder()
                .title("x")
                .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("title", "x"), entry("visibilityLevel", "private"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateSnippetInput input = GitLabCreateSnippetInputBuilder.builder()
                .clientMutationId("x")
                .title("x")
                .description("x")
                .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                .projectPath("x")
                .uploadedFiles(List.of("x"))
                .blobActions(List.of(GitLabSnippetBlobActionInputTypeBuilder.builder()
                        .action(GitLabSnippetBlobActionEnum.CREATE)
                        .filePath("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("visibilityLevel", "private"),
                        entry("projectPath", "x"),
                        entry("uploadedFiles", List.of("x")),
                        entry(
                                "blobActions",
                                List.of(Map.ofEntries(entry("action", "create"), entry("filePath", "x")))));
    }
}
