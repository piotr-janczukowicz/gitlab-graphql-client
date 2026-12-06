package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNegatedValueStreamAnalyticsIssuableFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabNegatedValueStreamAnalyticsIssuableFilterInput input =
                GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabNegatedValueStreamAnalyticsIssuableFilterInput input =
                GitLabNegatedValueStreamAnalyticsIssuableFilterInputBuilder.builder()
                        .assigneeUsernames(List.of("x"))
                        .authorUsername("x")
                        .milestoneTitle("x")
                        .labelNames(List.of("x"))
                        .epicId("x")
                        .iterationId("x")
                        .weight(1)
                        .myReactionEmoji("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("assigneeUsernames", List.of("x")),
                        entry("authorUsername", "x"),
                        entry("milestoneTitle", "x"),
                        entry("labelNames", List.of("x")),
                        entry("epicId", "x"),
                        entry("iterationId", "x"),
                        entry("weight", 1),
                        entry("myReactionEmoji", "x"));
    }
}
