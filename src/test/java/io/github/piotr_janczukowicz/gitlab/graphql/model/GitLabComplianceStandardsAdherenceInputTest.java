package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceStandardsAdherenceInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabComplianceStandardsAdherenceInput input =
                GitLabComplianceStandardsAdherenceInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceStandardsAdherenceInput input = GitLabComplianceStandardsAdherenceInputBuilder.builder()
                .checkName(GitLabComplianceStandardsAdherenceCheckName.PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR)
                .standard(GitLabComplianceStandardsAdherenceStandard.GITLAB)
                .projectIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("checkName", "PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR"),
                        entry("standard", "GITLAB"),
                        entry("projectIds", List.of("x")));
    }
}
