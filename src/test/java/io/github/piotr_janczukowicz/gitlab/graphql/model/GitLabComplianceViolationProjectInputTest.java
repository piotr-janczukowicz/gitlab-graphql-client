package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceViolationProjectInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabComplianceViolationProjectInput input =
                GitLabComplianceViolationProjectInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceViolationProjectInput input = GitLabComplianceViolationProjectInputBuilder.builder()
                .mergedBefore(LocalDate.of(2024, 5, 1))
                .mergedAfter(LocalDate.of(2024, 5, 1))
                .targetBranch("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("mergedBefore", "2024-05-01"),
                        entry("mergedAfter", "2024-05-01"),
                        entry("targetBranch", "x"));
    }
}
