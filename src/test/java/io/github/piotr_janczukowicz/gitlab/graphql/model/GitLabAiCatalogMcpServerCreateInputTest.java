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
class GitLabAiCatalogMcpServerCreateInputTest {

    private static GitLabAiCatalogMcpServerCreateInputBuilder valid() {
        return GitLabAiCatalogMcpServerCreateInputBuilder.builder(ModelCatalogFixtures.aiCatalogMcpServerCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("transport", valid().transport(null)),
                Arguments.of("authType", valid().authType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiCatalogMcpServerCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenOauthClientSecretIsACredential() {
        final GitLabAiCatalogMcpServerCreateInput value = GitLabAiCatalogMcpServerCreateInputBuilder.builder(
                        ModelCatalogFixtures.aiCatalogMcpServerCreateInput())
                .oauthClientSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("oauthClientSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.oauthClientSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogMcpServerCreateInput input = GitLabAiCatalogMcpServerCreateInputBuilder.builder()
                .name("x")
                .url("x")
                .transport(GitLabAiCatalogMcpServerTransport.HTTP)
                .authType(GitLabAiCatalogMcpServerAuthType.OAUTH)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"), entry("url", "x"), entry("transport", "HTTP"), entry("authType", "OAUTH"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogMcpServerCreateInput input = GitLabAiCatalogMcpServerCreateInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .description("x")
                .url("x")
                .homepageUrl("x")
                .transport(GitLabAiCatalogMcpServerTransport.HTTP)
                .authType(GitLabAiCatalogMcpServerAuthType.OAUTH)
                .oauthClientId("x")
                .oauthClientSecret("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("url", "x"),
                        entry("homepageUrl", "x"),
                        entry("transport", "HTTP"),
                        entry("authType", "OAUTH"),
                        entry("oauthClientId", "x"),
                        entry("oauthClientSecret", "x"));
    }
}
