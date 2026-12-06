package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateEpicBoardListInputTest {

    @Test
    void constructor_shouldRefuseNull_whenListIdIsNull() {
        final GitLabUpdateEpicBoardListInputBuilder builder = GitLabUpdateEpicBoardListInputBuilder.builder(
                        ModelCatalogFixtures.updateEpicBoardListInput())
                .listId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("listId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateEpicBoardListInput input =
                GitLabUpdateEpicBoardListInputBuilder.builder().listId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("listId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateEpicBoardListInput input = GitLabUpdateEpicBoardListInputBuilder.builder()
                .clientMutationId("x")
                .position(1)
                .collapsed(true)
                .listId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("position", 1),
                        entry("collapsed", true),
                        entry("listId", "x"));
    }
}
