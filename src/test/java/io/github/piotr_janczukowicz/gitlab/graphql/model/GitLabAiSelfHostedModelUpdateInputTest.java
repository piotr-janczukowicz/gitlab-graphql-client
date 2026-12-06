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
class GitLabAiSelfHostedModelUpdateInputTest {

    private static GitLabAiSelfHostedModelUpdateInputBuilder valid() {
        return GitLabAiSelfHostedModelUpdateInputBuilder.builder(ModelCatalogFixtures.aiSelfHostedModelUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("model", valid().model(null)),
                Arguments.of("provider", valid().provider(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiSelfHostedModelUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenApiTokenIsACredential() {
        final GitLabAiSelfHostedModelUpdateInput value = GitLabAiSelfHostedModelUpdateInputBuilder.builder(
                        ModelCatalogFixtures.aiSelfHostedModelUpdateInput())
                .apiToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("apiToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.apiToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiSelfHostedModelUpdateInput input = GitLabAiSelfHostedModelUpdateInputBuilder.builder()
                .id("x")
                .name("x")
                .model(GitLabAiAcceptedSelfHostedModels.CODEGEMMA)
                .provider(GitLabAiSelfHostedModelProvider.API)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"), entry("name", "x"), entry("model", "CODEGEMMA"), entry("provider", "API"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiSelfHostedModelUpdateInput input = GitLabAiSelfHostedModelUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .name("x")
                .model(GitLabAiAcceptedSelfHostedModels.CODEGEMMA)
                .endpoint("x")
                .apiToken("x")
                .identifier("x")
                .iamRole("x")
                .provider(GitLabAiSelfHostedModelProvider.API)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("model", "CODEGEMMA"),
                        entry("endpoint", "x"),
                        entry("apiToken", "x"),
                        entry("identifier", "x"),
                        entry("iamRole", "x"),
                        entry("provider", "API"));
    }
}
