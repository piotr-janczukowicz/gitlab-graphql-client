package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUnionedMergeRequestFilterInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUnionedMergeRequestFilterInput input =
                GitLabUnionedMergeRequestFilterInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUnionedMergeRequestFilterInput input = GitLabUnionedMergeRequestFilterInputBuilder.builder()
                .reviewerWildcard(GitLabReviewerWildcardId.NONE)
                .onlyReviewerUsername("x")
                .assigneeUsernames(List.of("x"))
                .reviewStates(List.of(GitLabMergeRequestReviewState.UNREVIEWED))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("reviewerWildcard", "NONE"),
                        entry("onlyReviewerUsername", "x"),
                        entry("assigneeUsernames", List.of("x")),
                        entry("reviewStates", List.of("UNREVIEWED")));
    }
}
