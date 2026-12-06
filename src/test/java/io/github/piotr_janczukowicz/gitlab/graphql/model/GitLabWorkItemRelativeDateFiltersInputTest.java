package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemRelativeDateFiltersInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemRelativeDateFiltersInput input =
                GitLabWorkItemRelativeDateFiltersInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemRelativeDateFiltersInput input = GitLabWorkItemRelativeDateFiltersInputBuilder.builder()
                .createdAfter(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .createdBefore(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .updatedAfter(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .updatedBefore(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .closedAfter(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .closedBefore(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .dueAfter(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .dueBefore(GitLabWorkItemRelativeDateInputBuilder.builder()
                        .amount(1)
                        .unit(GitLabWorkItemRelativeDateUnit.DAY)
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("createdAfter", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))),
                        entry("createdBefore", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))),
                        entry("updatedAfter", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))),
                        entry("updatedBefore", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))),
                        entry("closedAfter", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))),
                        entry("closedBefore", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))),
                        entry("dueAfter", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))),
                        entry("dueBefore", Map.ofEntries(entry("amount", 1), entry("unit", "DAY"))));
    }
}
