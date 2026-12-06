package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabAuditEventsAmazonS3ConfigurationCreateInputTest {

    private static GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder valid() {
        return GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder.builder(
                ModelCatalogFixtures.auditEventsAmazonS3ConfigurationCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupPath", valid().groupPath(null)),
                Arguments.of("accessKeyXid", valid().accessKeyXid(null)),
                Arguments.of("secretAccessKey", valid().secretAccessKey(null)),
                Arguments.of("bucketName", valid().bucketName(null)),
                Arguments.of("awsRegion", valid().awsRegion(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretAccessKeyIsACredential() {
        final GitLabAuditEventsAmazonS3ConfigurationCreateInput value =
                GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsAmazonS3ConfigurationCreateInput())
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
        final GitLabAuditEventsAmazonS3ConfigurationCreateInput input =
                GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder.builder()
                        .groupPath("x")
                        .accessKeyXid("x")
                        .secretAccessKey("x")
                        .bucketName("x")
                        .awsRegion("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("groupPath", "x"),
                        entry("accessKeyXid", "x"),
                        entry("secretAccessKey", "x"),
                        entry("bucketName", "x"),
                        entry("awsRegion", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsAmazonS3ConfigurationCreateInput input =
                GitLabAuditEventsAmazonS3ConfigurationCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .groupPath("x")
                        .accessKeyXid("x")
                        .secretAccessKey("x")
                        .bucketName("x")
                        .awsRegion("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("groupPath", "x"),
                        entry("accessKeyXid", "x"),
                        entry("secretAccessKey", "x"),
                        entry("bucketName", "x"),
                        entry("awsRegion", "x"));
    }
}
