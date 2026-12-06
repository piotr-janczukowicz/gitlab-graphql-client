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
class GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder builder =
                GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.instanceGoogleCloudLoggingConfigurationUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toString_shouldMaskTheValue_whenPrivateKeyIsACredential() {
        final GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput value =
                GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.instanceGoogleCloudLoggingConfigurationUpdateInput())
                        .privateKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("privateKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.privateKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput input =
                GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabInstanceGoogleCloudLoggingConfigurationUpdateInput input =
                GitLabInstanceGoogleCloudLoggingConfigurationUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .googleProjectIdName("x")
                        .clientEmail("x")
                        .logIdName("x")
                        .privateKey("x")
                        .active(true)
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("googleProjectIdName", "x"),
                        entry("clientEmail", "x"),
                        entry("logIdName", "x"),
                        entry("privateKey", "x"),
                        entry("active", true),
                        entry("id", "x"));
    }
}
