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
class GitLabComplianceRequirementsControlInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabComplianceRequirementsControlInputBuilder builder =
                GitLabComplianceRequirementsControlInputBuilder.builder(
                                ModelCatalogFixtures.complianceRequirementsControlInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretTokenIsACredential() {
        final GitLabComplianceRequirementsControlInput value = GitLabComplianceRequirementsControlInputBuilder.builder(
                        ModelCatalogFixtures.complianceRequirementsControlInput())
                .secretToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secretToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secretToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabComplianceRequirementsControlInput input = GitLabComplianceRequirementsControlInputBuilder.builder()
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceRequirementsControlInput input = GitLabComplianceRequirementsControlInputBuilder.builder()
                .name("x")
                .expression("x")
                .controlType("x")
                .externalControlName("x")
                .externalUrl("x")
                .secretToken("x")
                .pingEnabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("expression", "x"),
                        entry("controlType", "x"),
                        entry("externalControlName", "x"),
                        entry("externalUrl", "x"),
                        entry("secretToken", "x"),
                        entry("pingEnabled", true));
    }
}
