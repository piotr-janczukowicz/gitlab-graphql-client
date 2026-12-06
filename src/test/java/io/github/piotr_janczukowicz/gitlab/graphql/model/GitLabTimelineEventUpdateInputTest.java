package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimelineEventUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabTimelineEventUpdateInputBuilder builder = GitLabTimelineEventUpdateInputBuilder.builder(
                        ModelCatalogFixtures.timelineEventUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTimelineEventUpdateInput input =
                GitLabTimelineEventUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTimelineEventUpdateInput input = GitLabTimelineEventUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .note("x")
                .occurredAt(Instant.parse("2024-05-01T10:15:30Z"))
                .timelineEventTagNames(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("note", "x"),
                        entry("occurredAt", "2024-05-01T10:15:30Z"),
                        entry("timelineEventTagNames", List.of("x")));
    }
}
