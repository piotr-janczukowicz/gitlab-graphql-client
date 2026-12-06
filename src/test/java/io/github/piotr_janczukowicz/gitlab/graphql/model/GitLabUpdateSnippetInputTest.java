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
class GitLabUpdateSnippetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateSnippetInputBuilder builder = GitLabUpdateSnippetInputBuilder.builder(
                        ModelCatalogFixtures.updateSnippetInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateSnippetInput input =
                GitLabUpdateSnippetInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateSnippetInput input = GitLabUpdateSnippetInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .title("x")
                .description("x")
                .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                .blobActions(List.of(GitLabSnippetBlobActionInputTypeBuilder.builder()
                        .action(GitLabSnippetBlobActionEnum.CREATE)
                        .filePath("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("visibilityLevel", "private"),
                        entry(
                                "blobActions",
                                List.of(Map.ofEntries(entry("action", "create"), entry("filePath", "x")))));
    }
}
