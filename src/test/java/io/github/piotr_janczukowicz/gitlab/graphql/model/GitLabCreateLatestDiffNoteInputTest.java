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
class GitLabCreateLatestDiffNoteInputTest {

    private static GitLabCreateLatestDiffNoteInputBuilder valid() {
        return GitLabCreateLatestDiffNoteInputBuilder.builder(ModelCatalogFixtures.createLatestDiffNoteInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("body", valid().body(null)),
                Arguments.of("filePath", valid().filePath(null)),
                Arguments.of("noteableId", valid().noteableId(null)),
                Arguments.of("headSha", valid().headSha(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCreateLatestDiffNoteInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateLatestDiffNoteInput input = GitLabCreateLatestDiffNoteInputBuilder.builder()
                .body("x")
                .filePath("x")
                .noteableId("x")
                .headSha("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("body", "x"), entry("filePath", "x"), entry("noteableId", "x"), entry("headSha", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateLatestDiffNoteInput input = GitLabCreateLatestDiffNoteInputBuilder.builder()
                .clientMutationId("x")
                .body("x")
                .internal(true)
                .filePath("x")
                .newLine(1)
                .oldLine(1)
                .endNewLine(1)
                .endOldLine(1)
                .noteableId("x")
                .headSha("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("body", "x"),
                        entry("internal", true),
                        entry("filePath", "x"),
                        entry("newLine", 1),
                        entry("oldLine", 1),
                        entry("endNewLine", 1),
                        entry("endOldLine", 1),
                        entry("noteableId", "x"),
                        entry("headSha", "x"));
    }
}
