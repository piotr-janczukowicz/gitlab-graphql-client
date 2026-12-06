package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabEpicMoveListInputTest {

    private static GitLabEpicMoveListInputBuilder valid() {
        return GitLabEpicMoveListInputBuilder.builder(ModelCatalogFixtures.epicMoveListInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("boardId", valid().boardId(null)),
                Arguments.of("epicId", valid().epicId(null)),
                Arguments.of("toListId", valid().toListId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabEpicMoveListInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEpicMoveListInput input = GitLabEpicMoveListInputBuilder.builder()
                .boardId("x")
                .epicId("x")
                .toListId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("boardId", "x"), entry("epicId", "x"), entry("toListId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEpicMoveListInput input = GitLabEpicMoveListInputBuilder.builder()
                .clientMutationId("x")
                .boardId("x")
                .epicId("x")
                .fromListId("x")
                .toListId("x")
                .moveBeforeId("x")
                .moveAfterId("x")
                .positionInList(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("boardId", "x"),
                        entry("epicId", "x"),
                        entry("fromListId", "x"),
                        entry("toListId", "x"),
                        entry("moveBeforeId", "x"),
                        entry("moveAfterId", "x"),
                        entry("positionInList", 1));
    }
}
