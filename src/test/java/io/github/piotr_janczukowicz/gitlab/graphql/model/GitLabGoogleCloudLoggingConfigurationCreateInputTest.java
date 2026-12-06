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
class GitLabGoogleCloudLoggingConfigurationCreateInputTest {

    private static GitLabGoogleCloudLoggingConfigurationCreateInputBuilder valid() {
        return GitLabGoogleCloudLoggingConfigurationCreateInputBuilder.builder(
                ModelCatalogFixtures.googleCloudLoggingConfigurationCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupPath", valid().groupPath(null)),
                Arguments.of("googleProjectIdName", valid().googleProjectIdName(null)),
                Arguments.of("clientEmail", valid().clientEmail(null)),
                Arguments.of("privateKey", valid().privateKey(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGoogleCloudLoggingConfigurationCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenPrivateKeyIsACredential() {
        final GitLabGoogleCloudLoggingConfigurationCreateInput value =
                GitLabGoogleCloudLoggingConfigurationCreateInputBuilder.builder(
                                ModelCatalogFixtures.googleCloudLoggingConfigurationCreateInput())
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
        final GitLabGoogleCloudLoggingConfigurationCreateInput input =
                GitLabGoogleCloudLoggingConfigurationCreateInputBuilder.builder()
                        .groupPath("x")
                        .googleProjectIdName("x")
                        .clientEmail("x")
                        .privateKey("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("groupPath", "x"),
                        entry("googleProjectIdName", "x"),
                        entry("clientEmail", "x"),
                        entry("privateKey", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGoogleCloudLoggingConfigurationCreateInput input =
                GitLabGoogleCloudLoggingConfigurationCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .groupPath("x")
                        .googleProjectIdName("x")
                        .clientEmail("x")
                        .logIdName("x")
                        .privateKey("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("groupPath", "x"),
                        entry("googleProjectIdName", "x"),
                        entry("clientEmail", "x"),
                        entry("logIdName", "x"),
                        entry("privateKey", "x"));
    }
}
