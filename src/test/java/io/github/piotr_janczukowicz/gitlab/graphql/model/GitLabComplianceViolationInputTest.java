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
class GitLabComplianceViolationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabComplianceViolationInput input =
                GitLabComplianceViolationInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceViolationInput input = GitLabComplianceViolationInputBuilder.builder()
                .mergedBefore(LocalDate.of(2024, 5, 1))
                .mergedAfter(LocalDate.of(2024, 5, 1))
                .targetBranch("x")
                .projectIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("mergedBefore", "2024-05-01"),
                        entry("mergedAfter", "2024-05-01"),
                        entry("targetBranch", "x"),
                        entry("projectIds", List.of("x")));
    }
}
