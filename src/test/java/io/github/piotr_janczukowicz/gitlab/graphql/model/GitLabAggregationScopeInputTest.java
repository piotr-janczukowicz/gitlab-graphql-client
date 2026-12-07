package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAggregationScopeInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAggregationScopeInput input =
                GitLabAggregationScopeInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAggregationScopeInput input = GitLabAggregationScopeInputBuilder.builder()
                .groupFullPaths(List.of("x"))
                .projectFullPaths(List.of("x"))
                .workforceUnitIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("groupFullPaths", List.of("x")),
                        entry("projectFullPaths", List.of("x")),
                        entry("workforceUnitIds", List.of("x")));
    }
}
