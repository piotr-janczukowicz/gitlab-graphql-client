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
class GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEventTypeFiltersIsNull() {
        final GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder builder =
                GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsStreamingDestinationInstanceEventsRemoveInput())
                        .eventTypeFilters(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("eventTypeFilters");
    }

    @Test
    void constructor_shouldRefuseNull_whenDestinationIdIsNull() {
        final GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder builder =
                GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsStreamingDestinationInstanceEventsRemoveInput())
                        .destinationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("destinationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput input =
                GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder.builder()
                        .eventTypeFilters(List.of("x"))
                        .destinationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("eventTypeFilters", List.of("x")), entry("destinationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInput input =
                GitLabAuditEventsStreamingDestinationInstanceEventsRemoveInputBuilder.builder()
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
