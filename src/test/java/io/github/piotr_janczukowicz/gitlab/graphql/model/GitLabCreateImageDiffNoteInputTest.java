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
class GitLabCreateImageDiffNoteInputTest {

    private static GitLabCreateImageDiffNoteInputBuilder valid() {
        return GitLabCreateImageDiffNoteInputBuilder.builder(ModelCatalogFixtures.createImageDiffNoteInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("noteableId", valid().noteableId(null)),
                Arguments.of("body", valid().body(null)),
                Arguments.of("position", valid().position(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCreateImageDiffNoteInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateImageDiffNoteInput input = GitLabCreateImageDiffNoteInputBuilder.builder()
                .noteableId("x")
                .body("x")
                .position(GitLabDiffImagePositionInputBuilder.builder()
                        .headSha("x")
                        .startSha("x")
                        .paths(GitLabDiffPathsInputBuilder.builder().build())
                        .height(1)
                        .width(1)
                        .x(1)
                        .y(1)
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("noteableId", "x"),
                        entry("body", "x"),
                        entry(
                                "position",
                                Map.ofEntries(
                                        entry("headSha", "x"),
                                        entry("startSha", "x"),
                                        entry("paths", Map.ofEntries()),
                                        entry("height", 1),
                                        entry("width", 1),
                                        entry("x", 1),
                                        entry("y", 1))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateImageDiffNoteInput input = GitLabCreateImageDiffNoteInputBuilder.builder()
                .clientMutationId("x")
                .noteableId("x")
                .body("x")
                .internal(true)
                .position(GitLabDiffImagePositionInputBuilder.builder()
                        .headSha("x")
                        .startSha("x")
                        .paths(GitLabDiffPathsInputBuilder.builder().build())
                        .height(1)
                        .width(1)
                        .x(1)
                        .y(1)
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("noteableId", "x"),
                        entry("body", "x"),
                        entry("internal", true),
                        entry(
                                "position",
                                Map.ofEntries(
                                        entry("headSha", "x"),
                                        entry("startSha", "x"),
                                        entry("paths", Map.ofEntries()),
                                        entry("height", 1),
                                        entry("width", 1),
                                        entry("x", 1),
                                        entry("y", 1))));
    }
}
