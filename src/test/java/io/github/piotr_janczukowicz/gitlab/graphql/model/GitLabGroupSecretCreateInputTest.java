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
class GitLabGroupSecretCreateInputTest {

    private static GitLabGroupSecretCreateInputBuilder valid() {
        return GitLabGroupSecretCreateInputBuilder.builder(ModelCatalogFixtures.groupSecretCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupPath", valid().groupPath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("secret", valid().secret(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("isProtected", valid().isProtected(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabGroupSecretCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitLabGroupSecretCreateInput value = GitLabGroupSecretCreateInputBuilder.builder(
                        ModelCatalogFixtures.groupSecretCreateInput())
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
        final GitLabGroupSecretCreateInput input = GitLabGroupSecretCreateInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .secret("x")
                .environment("x")
                .isProtected(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("groupPath", "x"),
                        entry("name", "x"),
                        entry("secret", "x"),
                        entry("environment", "x"),
                        entry("protected", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupSecretCreateInput input = GitLabGroupSecretCreateInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .name("x")
                .description("x")
                .secret("x")
                .environment("x")
                .isProtected(true)
                .rotationIntervalDays(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("secret", "x"),
                        entry("environment", "x"),
                        entry("protected", true),
                        entry("rotationIntervalDays", 1));
    }
}
