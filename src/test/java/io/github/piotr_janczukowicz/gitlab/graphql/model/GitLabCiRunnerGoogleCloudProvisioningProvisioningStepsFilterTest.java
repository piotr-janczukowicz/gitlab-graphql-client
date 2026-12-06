package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenRunnerTokenIsACredential() {
        final GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter value =
                GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder.builder(
                                ModelCatalogFixtures.ciRunnerGoogleCloudProvisioningProvisioningStepsFilter())
                        .runnerToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("runnerToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.runnerToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
