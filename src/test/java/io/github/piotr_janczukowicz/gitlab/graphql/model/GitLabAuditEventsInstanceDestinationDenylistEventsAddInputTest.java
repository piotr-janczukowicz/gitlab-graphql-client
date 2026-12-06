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
class GitLabAuditEventsInstanceDestinationDenylistEventsAddInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDestinationIdIsNull() {
        final GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder builder =
                GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsInstanceDestinationDenylistEventsAddInput())
                        .destinationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("destinationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenEventTypeFiltersIsNull() {
        final GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder builder =
                GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder.builder(
                                ModelCatalogFixtures.auditEventsInstanceDestinationDenylistEventsAddInput())
                        .eventTypeFilters(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("eventTypeFilters");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAuditEventsInstanceDestinationDenylistEventsAddInput input =
                GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder.builder()
                        .destinationId("x")
                        .eventTypeFilters(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("destinationId", "x"), entry("eventTypeFilters", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAuditEventsInstanceDestinationDenylistEventsAddInput input =
                GitLabAuditEventsInstanceDestinationDenylistEventsAddInputBuilder.builder()
                        .clientMutationId("x")
                        .destinationId("x")
                        .eventTypeFilters(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("destinationId", "x"),
                        entry("eventTypeFilters", List.of("x")));
    }
}
