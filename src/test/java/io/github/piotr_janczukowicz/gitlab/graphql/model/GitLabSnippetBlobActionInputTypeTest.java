package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSnippetBlobActionInputTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabSnippetBlobActionInputTypeBuilder builder = GitLabSnippetBlobActionInputTypeBuilder.builder(
                        ModelCatalogFixtures.snippetBlobActionInputType())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenFilePathIsNull() {
        final GitLabSnippetBlobActionInputTypeBuilder builder = GitLabSnippetBlobActionInputTypeBuilder.builder(
                        ModelCatalogFixtures.snippetBlobActionInputType())
                .filePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSnippetBlobActionInputType input = GitLabSnippetBlobActionInputTypeBuilder.builder()
                .action(GitLabSnippetBlobActionEnum.CREATE)
                .filePath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("action", "create"), entry("filePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSnippetBlobActionInputType input = GitLabSnippetBlobActionInputTypeBuilder.builder()
                .action(GitLabSnippetBlobActionEnum.CREATE)
                .previousPath("x")
                .filePath("x")
                .content("x")
                .contentFile(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("action", "create"),
                        entry("previousPath", "x"),
                        entry("filePath", "x"),
                        entry("content", "x"),
                        entry("contentFile", Upload.of("a.txt", "text/plain", new byte[] {1})));
    }
}
