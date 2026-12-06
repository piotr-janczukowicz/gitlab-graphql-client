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
class GitLabInstanceAuditEventStreamingDestinationsUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder builder =
                GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder.builder(
                                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretTokenIsACredential() {
        final GitLabInstanceAuditEventStreamingDestinationsUpdateInput value =
                GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder.builder(
                                ModelCatalogFixtures.instanceAuditEventStreamingDestinationsUpdateInput())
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
        final GitLabInstanceAuditEventStreamingDestinationsUpdateInput input =
                GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabInstanceAuditEventStreamingDestinationsUpdateInput input =
                GitLabInstanceAuditEventStreamingDestinationsUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .config(GitLabJson.of("text"))
                        .name("x")
                        .category("x")
                        .secretToken("x")
                        .active(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("config", GitLabJson.of("text")),
                        entry("name", "x"),
                        entry("category", "x"),
                        entry("secretToken", "x"),
                        entry("active", true));
    }
}
