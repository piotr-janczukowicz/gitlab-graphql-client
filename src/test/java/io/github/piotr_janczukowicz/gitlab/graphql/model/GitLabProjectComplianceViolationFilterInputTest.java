package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectComplianceViolationFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectComplianceViolationFilterInput input =
                GitLabProjectComplianceViolationFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectComplianceViolationFilterInput input =
                GitLabProjectComplianceViolationFilterInputBuilder.builder()
                        .projectId("x")
                        .controlId("x")
                        .status(List.of(GitLabComplianceViolationStatus.DETECTED))
                        .createdBefore(LocalDate.of(2024, 5, 1))
                        .createdAfter(LocalDate.of(2024, 5, 1))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectId", "x"),
                        entry("controlId", "x"),
                        entry("status", List.of("DETECTED")),
                        entry("createdBefore", "2024-05-01"),
                        entry("createdAfter", "2024-05-01"));
    }
}
