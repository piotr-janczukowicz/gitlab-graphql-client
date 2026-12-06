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
class GitLabAnthropicComplianceIntegrationUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabAnthropicComplianceIntegrationUpdateInputBuilder builder =
                GitLabAnthropicComplianceIntegrationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.anthropicComplianceIntegrationUpdateInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toString_shouldMaskTheValue_whenApiKeyIsACredential() {
        final GitLabAnthropicComplianceIntegrationUpdateInput value =
                GitLabAnthropicComplianceIntegrationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.anthropicComplianceIntegrationUpdateInput())
                        .apiKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("apiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.apiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAnthropicComplianceIntegrationUpdateInput input =
                GitLabAnthropicComplianceIntegrationUpdateInputBuilder.builder()
                        .groupPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAnthropicComplianceIntegrationUpdateInput input =
                GitLabAnthropicComplianceIntegrationUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .groupPath("x")
                        .apiKey("x")
                        .enabled(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("apiKey", "x"),
                        entry("enabled", true));
    }
}
