package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicBoardListDestroyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenListIdIsNull() {
        final GitLabEpicBoardListDestroyInputBuilder builder = GitLabEpicBoardListDestroyInputBuilder.builder(
                        ModelCatalogFixtures.epicBoardListDestroyInput())
                .listId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("listId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEpicBoardListDestroyInput input =
                GitLabEpicBoardListDestroyInputBuilder.builder().listId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("listId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEpicBoardListDestroyInput input = GitLabEpicBoardListDestroyInputBuilder.builder()
                .clientMutationId("x")
                .listId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("listId", "x"));
    }
}
