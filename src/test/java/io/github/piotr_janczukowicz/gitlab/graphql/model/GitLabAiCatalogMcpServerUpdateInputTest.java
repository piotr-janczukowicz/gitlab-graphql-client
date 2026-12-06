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
class GitLabAiCatalogMcpServerUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiCatalogMcpServerUpdateInputBuilder builder = GitLabAiCatalogMcpServerUpdateInputBuilder.builder(
                        ModelCatalogFixtures.aiCatalogMcpServerUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toString_shouldMaskTheValue_whenOauthClientSecretIsACredential() {
        final GitLabAiCatalogMcpServerUpdateInput value = GitLabAiCatalogMcpServerUpdateInputBuilder.builder(
                        ModelCatalogFixtures.aiCatalogMcpServerUpdateInput())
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
        final GitLabAiCatalogMcpServerUpdateInput input =
                GitLabAiCatalogMcpServerUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogMcpServerUpdateInput input = GitLabAiCatalogMcpServerUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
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
                        entry("id", "x"),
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
