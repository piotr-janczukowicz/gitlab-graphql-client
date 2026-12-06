package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabExternalAuditEventDestinationSelector {

    boolean active();

    String destinationUrl();

    List<String> eventTypeFilters();

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> headers(
            Paging paging, Function<GitLabAuditEventStreamingHeaderSelector, R> selection);

    String id();

    String name();

    <R extends @Nullable Object> @Nullable R namespaceFilter(
            Function<GitLabAuditEventStreamingHttpNamespaceFilterSelector, R> selection);

    String verificationToken();
}
