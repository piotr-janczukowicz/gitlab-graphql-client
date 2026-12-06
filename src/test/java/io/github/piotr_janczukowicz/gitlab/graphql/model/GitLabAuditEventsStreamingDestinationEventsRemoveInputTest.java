package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventsStreamingDestinationEventsRemoveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEventTypeFiltersIsNull() {
        final GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder builder =
                GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsStreamingDestinationEventsRemoveInput())
                        .eventTypeFilters(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("eventTypeFilters");
    }

    @Test
    void constructor_shouldRefuseNull_whenDestinationIdIsNull() {
        final GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder builder =
                GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsStreamingDestinationEventsRemoveInput())
                        .destinationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("destinationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsStreamingDestinationEventsRemoveInput input =
                GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder.builder()
                        .eventTypeFilters(List.of("x"))
                        .destinationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("eventTypeFilters", List.of("x")), entry("destinationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsStreamingDestinationEventsRemoveInput input =
                GitLabAuditEventsStreamingDestinationEventsRemoveInputBuilder.builder()
                        .clientMutationId("x")
                        .eventTypeFilters(List.of("x"))
                        .destinationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("eventTypeFilters", List.of("x")),
                        entry("destinationId", "x"));
    }
}
