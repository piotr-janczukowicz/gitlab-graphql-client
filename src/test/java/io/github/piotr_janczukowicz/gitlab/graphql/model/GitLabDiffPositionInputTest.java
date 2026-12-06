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
class GitLabDiffPositionInputTest {

    private static GitLabDiffPositionInputBuilder valid() {
        return GitLabDiffPositionInputBuilder.builder(ModelCatalogFixtures.diffPositionInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("startSha", valid().startSha(null)),
                Arguments.of("paths", valid().paths(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDiffPositionInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDiffPositionInput input = GitLabDiffPositionInputBuilder.builder()
                .headSha("x")
                .startSha("x")
                .paths(GitLabDiffPathsInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("headSha", "x"), entry("startSha", "x"), entry("paths", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDiffPositionInput input = GitLabDiffPositionInputBuilder.builder()
                .baseSha("x")
                .headSha("x")
                .startSha("x")
                .paths(GitLabDiffPathsInputBuilder.builder().build())
                .newLine(1)
                .oldLine(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("baseSha", "x"),
                        entry("headSha", "x"),
                        entry("startSha", "x"),
                        entry("paths", Map.ofEntries()),
                        entry("newLine", 1),
                        entry("oldLine", 1));
    }
}
