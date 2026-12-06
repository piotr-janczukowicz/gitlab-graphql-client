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
class GitLabProjectSecretCreateInputTest {

    private static GitLabProjectSecretCreateInputBuilder valid() {
        return GitLabProjectSecretCreateInputBuilder.builder(ModelCatalogFixtures.projectSecretCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("secret", valid().secret(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("branch", valid().branch(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectSecretCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitLabProjectSecretCreateInput value = GitLabProjectSecretCreateInputBuilder.builder(
                        ModelCatalogFixtures.projectSecretCreateInput())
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
        final GitLabProjectSecretCreateInput input = GitLabProjectSecretCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .secret("x")
                .environment("x")
                .branch("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("name", "x"),
                        entry("secret", "x"),
                        entry("environment", "x"),
                        entry("branch", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSecretCreateInput input = GitLabProjectSecretCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .name("x")
                .description("x")
                .secret("x")
                .environment("x")
                .branch("x")
                .rotationIntervalDays(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("secret", "x"),
                        entry("environment", "x"),
                        entry("branch", "x"),
                        entry("rotationIntervalDays", 1));
    }
}
