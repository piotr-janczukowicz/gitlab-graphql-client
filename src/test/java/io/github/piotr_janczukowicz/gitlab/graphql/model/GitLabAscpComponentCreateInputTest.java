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
class GitLabAscpComponentCreateInputTest {

    private static GitLabAscpComponentCreateInputBuilder valid() {
        return GitLabAscpComponentCreateInputBuilder.builder(ModelCatalogFixtures.ascpComponentCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("subDirectory", valid().subDirectory(null)),
                Arguments.of("scanId", valid().scanId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAscpComponentCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAscpComponentCreateInput input = GitLabAscpComponentCreateInputBuilder.builder()
                .projectPath("x")
                .title("x")
                .subDirectory("x")
                .scanId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("title", "x"),
                        entry("subDirectory", "x"),
                        entry("scanId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAscpComponentCreateInput input = GitLabAscpComponentCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .title("x")
                .subDirectory("x")
                .description("x")
                .expectedUserBehavior("x")
                .scanId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("title", "x"),
                        entry("subDirectory", "x"),
                        entry("description", "x"),
                        entry("expectedUserBehavior", "x"),
                        entry("scanId", "x"));
    }
}
