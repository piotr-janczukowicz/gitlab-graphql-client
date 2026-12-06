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
class GitLabAnthropicComplianceIntegrationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabAnthropicComplianceIntegrationCreateInputBuilder builder =
                GitLabAnthropicComplianceIntegrationCreateInputBuilder.builder(
                                ModelCatalogFixtures.anthropicComplianceIntegrationCreateInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenApiKeyIsNull() {
        final GitLabAnthropicComplianceIntegrationCreateInputBuilder builder =
                GitLabAnthropicComplianceIntegrationCreateInputBuilder.builder(
                                ModelCatalogFixtures.anthropicComplianceIntegrationCreateInput())
                        .apiKey(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("apiKey");
    }

    @Test
    void toString_shouldMaskTheValue_whenApiKeyIsACredential() {
        final GitLabAnthropicComplianceIntegrationCreateInput value =
                GitLabAnthropicComplianceIntegrationCreateInputBuilder.builder(
                                ModelCatalogFixtures.anthropicComplianceIntegrationCreateInput())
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
        final GitLabAnthropicComplianceIntegrationCreateInput input =
                GitLabAnthropicComplianceIntegrationCreateInputBuilder.builder()
                        .groupPath("x")
                        .apiKey("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("apiKey", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAnthropicComplianceIntegrationCreateInput input =
                GitLabAnthropicComplianceIntegrationCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .groupPath("x")
                        .apiKey("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("groupPath", "x"), entry("apiKey", "x"));
    }
}
