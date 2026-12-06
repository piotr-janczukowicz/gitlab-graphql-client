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
class GitLabUploadCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFileIsNull() {
        final GitLabUploadCreateInputBuilder builder = GitLabUploadCreateInputBuilder.builder(
                        ModelCatalogFixtures.uploadCreateInput())
                .file(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("file");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUploadCreateInput input = GitLabUploadCreateInputBuilder.builder()
                .file(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("file", Upload.of("a.txt", "text/plain", new byte[] {1})));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUploadCreateInput input = GitLabUploadCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .groupPath("x")
                .file(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("groupPath", "x"),
                        entry("file", Upload.of("a.txt", "text/plain", new byte[] {1})));
    }
}
