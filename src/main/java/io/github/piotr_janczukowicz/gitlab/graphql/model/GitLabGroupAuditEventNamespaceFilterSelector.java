package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabGroupAuditEventNamespaceFilterSelector {

    <R extends @Nullable Object> R externalStreamingDestination(
            Function<GitLabGroupAuditEventStreamingDestinationSelector, R> selection);

    String id();

    <R extends @Nullable Object> R namespace(Function<GitLabNamespaceSelector, R> selection);
}
