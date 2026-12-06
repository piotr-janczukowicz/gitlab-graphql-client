package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabInstanceExternalAuditEventDestinationSelector {

    boolean active();

    String destinationUrl();

    List<String> eventTypeFilters();

    <R extends @Nullable Object> Connection<R> headers(
            Paging paging, Function<GitLabAuditEventsStreamingInstanceHeaderSelector, R> selection);

    String id();

    String name();

    String verificationToken();
}
