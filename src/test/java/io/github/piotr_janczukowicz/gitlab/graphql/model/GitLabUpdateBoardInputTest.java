package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateBoardInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateBoardInputBuilder builder = GitLabUpdateBoardInputBuilder.builder(
                        ModelCatalogFixtures.updateBoardInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateBoardInput input =
                GitLabUpdateBoardInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateBoardInput input = GitLabUpdateBoardInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .hideBacklogList(true)
                .hideClosedList(true)
                .id("x")
                .assigneeId("x")
                .milestoneId("x")
                .iterationId("x")
                .iterationCadenceId("x")
                .weight(1)
                .labels(List.of("x"))
                .labelIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("hideBacklogList", true),
                        entry("hideClosedList", true),
                        entry("id", "x"),
                        entry("assigneeId", "x"),
                        entry("milestoneId", "x"),
                        entry("iterationId", "x"),
                        entry("iterationCadenceId", "x"),
                        entry("weight", 1),
                        entry("labels", List.of("x")),
                        entry("labelIds", List.of("x")));
    }
}
