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
class GitLabClusterAgentUrlConfigurationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenClusterAgentIdIsNull() {
        final GitLabClusterAgentUrlConfigurationCreateInputBuilder builder =
                GitLabClusterAgentUrlConfigurationCreateInputBuilder.builder(
                                ModelCatalogFixtures.clusterAgentUrlConfigurationCreateInput())
                        .clusterAgentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clusterAgentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabClusterAgentUrlConfigurationCreateInputBuilder builder =
                GitLabClusterAgentUrlConfigurationCreateInputBuilder.builder(
                                ModelCatalogFixtures.clusterAgentUrlConfigurationCreateInput())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void toString_shouldMaskTheValue_whenClientKeyIsACredential() {
        final GitLabClusterAgentUrlConfigurationCreateInput value =
                GitLabClusterAgentUrlConfigurationCreateInputBuilder.builder(
                                ModelCatalogFixtures.clusterAgentUrlConfigurationCreateInput())
                        .clientKey("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("clientKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.clientKey()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabClusterAgentUrlConfigurationCreateInput input =
                GitLabClusterAgentUrlConfigurationCreateInputBuilder.builder()
                        .clusterAgentId("x")
                        .url("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clusterAgentId", "x"), entry("url", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabClusterAgentUrlConfigurationCreateInput input =
                GitLabClusterAgentUrlConfigurationCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .clusterAgentId("x")
                        .url("x")
                        .clientCert("x")
                        .clientKey("x")
                        .caCert("x")
                        .tlsHost("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("clusterAgentId", "x"),
                        entry("url", "x"),
                        entry("clientCert", "x"),
                        entry("clientKey", "x"),
                        entry("caCert", "x"),
                        entry("tlsHost", "x"));
    }
}
