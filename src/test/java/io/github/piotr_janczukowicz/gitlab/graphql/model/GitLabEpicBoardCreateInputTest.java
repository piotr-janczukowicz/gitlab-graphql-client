package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicBoardCreateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEpicBoardCreateInput input =
                GitLabEpicBoardCreateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEpicBoardCreateInput input = GitLabEpicBoardCreateInputBuilder.builder()
                .clientMutationId("x")
                .displayColors(true)
                .name("x")
                .hideBacklogList(true)
                .hideClosedList(true)
                .labels(List.of("x"))
                .labelIds(List.of("x"))
                .groupPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("displayColors", true),
                        entry("name", "x"),
                        entry("hideBacklogList", true),
                        entry("hideClosedList", true),
                        entry("labels", List.of("x")),
                        entry("labelIds", List.of("x")),
                        entry("groupPath", "x"));
    }
}
