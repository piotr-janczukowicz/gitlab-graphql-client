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
class GitLabCommitActionTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabCommitActionBuilder builder = GitLabCommitActionBuilder.builder(ModelCatalogFixtures.commitAction())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenFilePathIsNull() {
        final GitLabCommitActionBuilder builder = GitLabCommitActionBuilder.builder(ModelCatalogFixtures.commitAction())
                .filePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCommitAction input = GitLabCommitActionBuilder.builder()
                .action(GitLabCommitActionMode.CREATE)
                .filePath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("action", "CREATE"), entry("filePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCommitAction input = GitLabCommitActionBuilder.builder()
                .action(GitLabCommitActionMode.CREATE)
                .content("x")
                .contentFile(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .encoding(GitLabCommitEncoding.TEXT)
                .executeFilemode(true)
                .filePath("x")
                .lastCommitId("x")
                .previousPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("action", "CREATE"),
                        entry("content", "x"),
                        entry("contentFile", Upload.of("a.txt", "text/plain", new byte[] {1})),
                        entry("encoding", "TEXT"),
                        entry("executeFilemode", true),
                        entry("filePath", "x"),
                        entry("lastCommitId", "x"),
                        entry("previousPath", "x"));
    }
}
