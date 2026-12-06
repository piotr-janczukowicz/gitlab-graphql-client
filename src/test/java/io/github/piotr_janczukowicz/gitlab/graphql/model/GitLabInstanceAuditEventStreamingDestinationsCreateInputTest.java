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
class GitLabInstanceAuditEventStreamingDestinationsCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenConfigIsNull() {
        final GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder builder =
                GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder.builder(
                                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsCreateInput())
                        .config(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("config");
    }

    @Test
    void constructor_shouldRefuseNull_whenCategoryIsNull() {
        final GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder builder =
                GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder.builder(
                                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsCreateInput())
                        .category(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("category");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretTokenIsACredential() {
        final GitLabInstanceAuditEventStreamingDestinationsCreateInput value =
                GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder.builder(
                                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsCreateInput())
                        .secretToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabInstanceAuditEventStreamingDestinationsCreateInput input =
                GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder.builder()
                        .config(GitLabJson.of("text"))
                        .category("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("config", GitLabJson.of("text")), entry("category", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabInstanceAuditEventStreamingDestinationsCreateInput input =
                GitLabInstanceAuditEventStreamingDestinationsCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .config(GitLabJson.of("text"))
                        .name("x")
                        .category("x")
                        .secretToken("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("config", GitLabJson.of("text")),
                        entry("name", "x"),
                        entry("category", "x"),
                        entry("secretToken", "x"));
    }
}
