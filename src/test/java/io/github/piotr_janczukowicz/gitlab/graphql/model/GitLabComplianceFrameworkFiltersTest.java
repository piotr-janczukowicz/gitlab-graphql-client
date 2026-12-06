package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceFrameworkFiltersTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabComplianceFrameworkFilters input =
                GitLabComplianceFrameworkFiltersBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceFrameworkFilters input = GitLabComplianceFrameworkFiltersBuilder.builder()
                .id("x")
                .ids(List.of("x"))
                .not(GitLabNegatedComplianceFrameworkFiltersBuilder.builder().build())
                .presenceFilter(GitLabComplianceFrameworkPresenceFilter.NONE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"),
                        entry("ids", List.of("x")),
                        entry("not", Map.ofEntries()),
                        entry("presenceFilter", "NONE"));
    }
}
