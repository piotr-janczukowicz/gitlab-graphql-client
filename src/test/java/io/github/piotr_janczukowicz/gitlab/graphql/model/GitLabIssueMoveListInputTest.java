package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabIssueMoveListInputTest {

    private static GitLabIssueMoveListInputBuilder valid() {
        return GitLabIssueMoveListInputBuilder.builder(ModelCatalogFixtures.issueMoveListInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("boardId", valid().boardId(null)),
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("iid", valid().iid(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabIssueMoveListInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabIssueMoveListInput input = GitLabIssueMoveListInputBuilder.builder()
                .boardId("x")
                .projectPath("x")
                .iid("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("boardId", "x"), entry("projectPath", "x"), entry("iid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabIssueMoveListInput input = GitLabIssueMoveListInputBuilder.builder()
                .clientMutationId("x")
                .boardId("x")
                .projectPath("x")
                .iid("x")
                .fromListId("x")
                .toListId("x")
                .moveBeforeId("x")
                .moveAfterId("x")
                .positionInList(1)
                .epicId(OptionalNull.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("boardId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("fromListId", "x"),
                        entry("toListId", "x"),
                        entry("moveBeforeId", "x"),
                        entry("moveAfterId", "x"),
                        entry("positionInList", 1),
                        entry("epicId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenEpicIdIsExplicitlyNull() {
        final GitLabIssueMoveListInput input = GitLabIssueMoveListInputBuilder.builder()
                .boardId("x")
                .projectPath("x")
                .iid("x")
                .epicId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("epicId", null);
    }
}
