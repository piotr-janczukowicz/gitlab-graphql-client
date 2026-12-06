package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupProjectRequirementComplianceStatusInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGroupProjectRequirementComplianceStatusInput input =
                GitLabGroupProjectRequirementComplianceStatusInputBuilder.builder()
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupProjectRequirementComplianceStatusInput input =
                GitLabGroupProjectRequirementComplianceStatusInputBuilder.builder()
                        .requirementId("x")
                        .frameworkId("x")
                        .projectId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("requirementId", "x"), entry("frameworkId", "x"), entry("projectId", "x"));
    }
}
