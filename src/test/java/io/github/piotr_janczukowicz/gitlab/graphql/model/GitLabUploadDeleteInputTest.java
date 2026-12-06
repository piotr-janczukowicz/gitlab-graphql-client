package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUploadDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSecretIsNull() {
        final GitLabUploadDeleteInputBuilder builder = GitLabUploadDeleteInputBuilder.builder(
                        ModelCatalogFixtures.uploadDeleteInput())
                .secret(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("secret");
    }

    @Test
    void constructor_shouldRefuseNull_whenFilenameIsNull() {
        final GitLabUploadDeleteInputBuilder builder = GitLabUploadDeleteInputBuilder.builder(
                        ModelCatalogFixtures.uploadDeleteInput())
                .filename(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filename");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitLabUploadDeleteInput value = GitLabUploadDeleteInputBuilder.builder(
                        ModelCatalogFixtures.uploadDeleteInput())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUploadDeleteInput input = GitLabUploadDeleteInputBuilder.builder()
                .secret("x")
                .filename("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("secret", "x"), entry("filename", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUploadDeleteInput input = GitLabUploadDeleteInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .groupPath("x")
                .secret("x")
                .filename("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("groupPath", "x"),
                        entry("secret", "x"),
                        entry("filename", "x"));
    }
}
