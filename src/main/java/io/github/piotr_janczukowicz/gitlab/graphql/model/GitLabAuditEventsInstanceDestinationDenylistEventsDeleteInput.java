package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput(
        @Nullable String clientMutationId, String destinationId, List<String> eventTypeFilters) {
    public GitLabAuditEventsInstanceDestinationDenylistEventsDeleteInput {
        requireNonNull(destinationId, "destinationId");
        eventTypeFilters = ListUtils.copyOf(eventTypeFilters, "eventTypeFilters");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("destinationId", destinationId)
                .value("eventTypeFilters", eventTypeFilters)
                .build();
    }
}
