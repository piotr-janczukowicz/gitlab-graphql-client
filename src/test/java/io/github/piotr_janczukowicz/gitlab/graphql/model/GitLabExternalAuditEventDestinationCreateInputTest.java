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
class GitLabExternalAuditEventDestinationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDestinationUrlIsNull() {
        final GitLabExternalAuditEventDestinationCreateInputBuilder builder =
                GitLabExternalAuditEventDestinationCreateInputBuilder.builder(
                                ModelCatalogFixtures.externalAuditEventDestinationCreateInput())
                        .destinationUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("destinationUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabExternalAuditEventDestinationCreateInputBuilder builder =
                GitLabExternalAuditEventDestinationCreateInputBuilder.builder(
                                ModelCatalogFixtures.externalAuditEventDestinationCreateInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toString_shouldMaskTheValue_whenVerificationTokenIsACredential() {
        final GitLabExternalAuditEventDestinationCreateInput value =
                GitLabExternalAuditEventDestinationCreateInputBuilder.builder(
                                ModelCatalogFixtures.externalAuditEventDestinationCreateInput())
                        .verificationToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("verificationToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.verificationToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabExternalAuditEventDestinationCreateInput input =
                GitLabExternalAuditEventDestinationCreateInputBuilder.builder()
                        .destinationUrl("x")
                        .groupPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("destinationUrl", "x"), entry("groupPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabExternalAuditEventDestinationCreateInput input =
                GitLabExternalAuditEventDestinationCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .destinationUrl("x")
                        .name("x")
                        .groupPath("x")
                        .verificationToken("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("destinationUrl", "x"),
                        entry("name", "x"),
                        entry("groupPath", "x"),
                        entry("verificationToken", "x"));
    }
}
