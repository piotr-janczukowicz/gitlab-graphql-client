package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAuditEventStreamingHttpNamespaceFilterSelector {

    <R extends @Nullable Object> R externalAuditEventDestination(
            Function<GitLabExternalAuditEventDestinationSelector, R> selection);

    String id();

    <R extends @Nullable Object> R namespace(Function<GitLabNamespaceSelector, R> selection);
}
