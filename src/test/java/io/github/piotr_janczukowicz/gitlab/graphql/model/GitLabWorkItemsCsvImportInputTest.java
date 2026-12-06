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
class GitLabWorkItemsCsvImportInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabWorkItemsCsvImportInputBuilder builder = GitLabWorkItemsCsvImportInputBuilder.builder(
                        ModelCatalogFixtures.workItemsCsvImportInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenFileIsNull() {
        final GitLabWorkItemsCsvImportInputBuilder builder = GitLabWorkItemsCsvImportInputBuilder.builder(
                        ModelCatalogFixtures.workItemsCsvImportInput())
                .file(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("file");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemsCsvImportInput input = GitLabWorkItemsCsvImportInputBuilder.builder()
                .projectPath("x")
                .file(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"), entry("file", Upload.of("a.txt", "text/plain", new byte[] {1})));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemsCsvImportInput input = GitLabWorkItemsCsvImportInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .file(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("file", Upload.of("a.txt", "text/plain", new byte[] {1})));
    }
}
