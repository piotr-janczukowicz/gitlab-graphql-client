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
class GitLabGroupAuditEventStreamingDestinationsCreateInputTest {

    private static GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder valid() {
        return GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder.builder(
                ModelCatalogFixtures.groupAuditEventStreamingDestinationsCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("config", valid().config(null)),
                Arguments.of("category", valid().category(null)),
                Arguments.of("groupPath", valid().groupPath(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretTokenIsACredential() {
        final GitLabGroupAuditEventStreamingDestinationsCreateInput value =
                GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder.builder(
                                ModelCatalogFixtures.groupAuditEventStreamingDestinationsCreateInput())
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
        final GitLabGroupAuditEventStreamingDestinationsCreateInput input =
                GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder.builder()
                        .config(GitLabJson.of("text"))
                        .category("x")
                        .groupPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("config", GitLabJson.of("text")), entry("category", "x"), entry("groupPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupAuditEventStreamingDestinationsCreateInput input =
                GitLabGroupAuditEventStreamingDestinationsCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .config(GitLabJson.of("text"))
                        .name("x")
                        .category("x")
                        .groupPath("x")
                        .secretToken("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("config", GitLabJson.of("text")),
                        entry("name", "x"),
                        entry("category", "x"),
                        entry("groupPath", "x"),
                        entry("secretToken", "x"));
    }
}
