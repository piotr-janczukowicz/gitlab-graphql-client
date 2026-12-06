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
class GitLabMavenUpstreamCreateInputTest {

    private static GitLabMavenUpstreamCreateInputBuilder valid() {
        return GitLabMavenUpstreamCreateInputBuilder.builder(ModelCatalogFixtures.mavenUpstreamCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabMavenUpstreamCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabMavenUpstreamCreateInput value = GitLabMavenUpstreamCreateInputBuilder.builder(
                        ModelCatalogFixtures.mavenUpstreamCreateInput())
                .password("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("password=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.password()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMavenUpstreamCreateInput input = GitLabMavenUpstreamCreateInputBuilder.builder()
                .id("x")
                .name("x")
                .url("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("name", "x"), entry("url", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMavenUpstreamCreateInput input = GitLabMavenUpstreamCreateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .name("x")
                .description("x")
                .url("x")
                .cacheValidityHours(1)
                .metadataCacheValidityHours(1)
                .username("x")
                .password("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("url", "x"),
                        entry("cacheValidityHours", 1),
                        entry("metadataCacheValidityHours", 1),
                        entry("username", "x"),
                        entry("password", "x"));
    }
}
