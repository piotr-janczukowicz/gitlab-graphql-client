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
class GitLabDiffImagePositionInputTest {

    private static GitLabDiffImagePositionInputBuilder valid() {
        return GitLabDiffImagePositionInputBuilder.builder(ModelCatalogFixtures.diffImagePositionInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("startSha", valid().startSha(null)),
                Arguments.of("paths", valid().paths(null)),
                Arguments.of("height", valid().height(null)),
                Arguments.of("width", valid().width(null)),
                Arguments.of("x", valid().x(null)),
                Arguments.of("y", valid().y(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDiffImagePositionInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDiffImagePositionInput input = GitLabDiffImagePositionInputBuilder.builder()
                .headSha("x")
                .startSha("x")
                .paths(GitLabDiffPathsInputBuilder.builder().build())
                .height(1)
                .width(1)
                .x(1)
                .y(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("headSha", "x"),
                        entry("startSha", "x"),
                        entry("paths", Map.ofEntries()),
                        entry("height", 1),
                        entry("width", 1),
                        entry("x", 1),
                        entry("y", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDiffImagePositionInput input = GitLabDiffImagePositionInputBuilder.builder()
                .baseSha("x")
                .headSha("x")
                .startSha("x")
                .paths(GitLabDiffPathsInputBuilder.builder().build())
                .height(1)
                .width(1)
                .x(1)
                .y(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("baseSha", "x"),
                        entry("headSha", "x"),
                        entry("startSha", "x"),
                        entry("paths", Map.ofEntries()),
                        entry("height", 1),
                        entry("width", 1),
                        entry("x", 1),
                        entry("y", 1));
    }
}
