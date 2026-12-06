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
class GitLabIterationCadenceCreateInputTest {

    private static GitLabIterationCadenceCreateInputBuilder valid() {
        return GitLabIterationCadenceCreateInputBuilder.builder(ModelCatalogFixtures.iterationCadenceCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupPath", valid().groupPath(null)),
                Arguments.of("automatic", valid().automatic(null)),
                Arguments.of("active", valid().active(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabIterationCadenceCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabIterationCadenceCreateInput input = GitLabIterationCadenceCreateInputBuilder.builder()
                .groupPath("x")
                .automatic(true)
                .active(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("automatic", true), entry("active", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabIterationCadenceCreateInput input = GitLabIterationCadenceCreateInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .title("x")
                .durationInWeeks(1)
                .iterationsInAdvance(1)
                .startDate(Instant.parse("2024-05-01T10:15:30Z"))
                .automatic(true)
                .active(true)
                .rollOver(true)
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("title", "x"),
                        entry("durationInWeeks", 1),
                        entry("iterationsInAdvance", 1),
                        entry("startDate", "2024-05-01T10:15:30Z"),
                        entry("automatic", true),
                        entry("active", true),
                        entry("rollOver", true),
                        entry("description", "x"));
    }
}
