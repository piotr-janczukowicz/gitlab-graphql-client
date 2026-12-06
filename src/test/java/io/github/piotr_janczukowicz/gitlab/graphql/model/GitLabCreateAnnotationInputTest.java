package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabCreateAnnotationInputTest {

    private static GitLabCreateAnnotationInputBuilder valid() {
        return GitLabCreateAnnotationInputBuilder.builder(ModelCatalogFixtures.createAnnotationInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("startingAt", valid().startingAt(null)),
                Arguments.of("dashboardPath", valid().dashboardPath(null)),
                Arguments.of("description", valid().description(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCreateAnnotationInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateAnnotationInput input = GitLabCreateAnnotationInputBuilder.builder()
                .startingAt(Instant.parse("2024-05-01T10:15:30Z"))
                .dashboardPath("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("startingAt", "2024-05-01T10:15:30Z"),
                        entry("dashboardPath", "x"),
                        entry("description", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateAnnotationInput input = GitLabCreateAnnotationInputBuilder.builder()
                .clientMutationId("x")
                .environmentId("x")
                .clusterId("x")
                .startingAt(Instant.parse("2024-05-01T10:15:30Z"))
                .endingAt(Instant.parse("2024-05-01T10:15:30Z"))
                .dashboardPath("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("environmentId", "x"),
                        entry("clusterId", "x"),
                        entry("startingAt", "2024-05-01T10:15:30Z"),
                        entry("endingAt", "2024-05-01T10:15:30Z"),
                        entry("dashboardPath", "x"),
                        entry("description", "x"));
    }
}
