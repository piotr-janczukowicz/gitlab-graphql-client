package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabTimelineEventCreateInputTest {

    private static GitLabTimelineEventCreateInputBuilder valid() {
        return GitLabTimelineEventCreateInputBuilder.builder(ModelCatalogFixtures.timelineEventCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("incidentId", valid().incidentId(null)),
                Arguments.of("note", valid().note(null)),
                Arguments.of("occurredAt", valid().occurredAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabTimelineEventCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTimelineEventCreateInput input = GitLabTimelineEventCreateInputBuilder.builder()
                .incidentId("x")
                .note("x")
                .occurredAt(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("incidentId", "x"), entry("note", "x"), entry("occurredAt", "2024-05-01T10:15:30Z"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTimelineEventCreateInput input = GitLabTimelineEventCreateInputBuilder.builder()
                .clientMutationId("x")
                .incidentId("x")
                .note("x")
                .occurredAt(Instant.parse("2024-05-01T10:15:30Z"))
                .timelineEventTagNames(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("incidentId", "x"),
                        entry("note", "x"),
                        entry("occurredAt", "2024-05-01T10:15:30Z"),
                        entry("timelineEventTagNames", List.of("x")));
    }
}
