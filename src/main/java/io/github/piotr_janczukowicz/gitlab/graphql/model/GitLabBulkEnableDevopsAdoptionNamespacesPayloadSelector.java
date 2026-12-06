package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> List<R> enabledNamespaces(
            Function<GitLabDevopsAdoptionEnabledNamespaceSelector, R> selection);

    List<String> errors();
}
