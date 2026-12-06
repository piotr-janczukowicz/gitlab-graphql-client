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
class GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder builder =
                GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsInstanceAmazonS3ConfigurationUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretAccessKeyIsACredential() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput value =
                GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsInstanceAmazonS3ConfigurationUpdateInput())
                        .secretAccessKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretAccessKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretAccessKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput input =
                GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput input =
                GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .name("x")
                        .accessKeyXid("x")
                        .secretAccessKey("x")
                        .bucketName("x")
                        .awsRegion("x")
                        .active(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("accessKeyXid", "x"),
                        entry("secretAccessKey", "x"),
                        entry("bucketName", "x"),
                        entry("awsRegion", "x"),
                        entry("active", true));
    }
}
