package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabAuditEventsStreamingDestinationInstanceEventsAddPayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    List<String> eventTypeFilters();
}
