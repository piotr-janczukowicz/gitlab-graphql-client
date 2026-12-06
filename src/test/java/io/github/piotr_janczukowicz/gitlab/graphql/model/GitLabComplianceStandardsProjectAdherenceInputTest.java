package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceStandardsProjectAdherenceInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabComplianceStandardsProjectAdherenceInput input =
                GitLabComplianceStandardsProjectAdherenceInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceStandardsProjectAdherenceInput input =
                GitLabComplianceStandardsProjectAdherenceInputBuilder.builder()
                        .checkName(GitLabComplianceStandardsAdherenceCheckName.PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR)
                        .standard(GitLabComplianceStandardsAdherenceStandard.GITLAB)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("checkName", "PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR"), entry("standard", "GITLAB"));
    }
}
