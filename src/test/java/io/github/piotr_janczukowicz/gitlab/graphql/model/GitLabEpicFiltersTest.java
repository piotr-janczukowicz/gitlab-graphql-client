package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicFiltersTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEpicFilters input = GitLabEpicFiltersBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEpicFilters input = GitLabEpicFiltersBuilder.builder()
                .labelName(List.of("x"))
                .authorUsername("x")
                .myReactionEmoji("x")
                .not(GitLabNegatedEpicBoardIssueInputBuilder.builder().build())
                .or(GitLabUnionedEpicFilterInputBuilder.builder().build())
                .search("x")
                .confidential(true)
                .customField(List.of(GitLabWorkItemWidgetCustomFieldFilterInputTypeBuilder.builder()
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("labelName", List.of("x")),
                        entry("authorUsername", "x"),
                        entry("myReactionEmoji", "x"),
                        entry("not", Map.ofEntries()),
                        entry("or", Map.ofEntries()),
                        entry("search", "x"),
                        entry("confidential", true),
                        entry("customField", List.of(Map.ofEntries())));
    }
}
