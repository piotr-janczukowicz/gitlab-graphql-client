package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAgentMetadataSelector {

    @Nullable String commit();

    @Nullable String podName();

    @Nullable String podNamespace();

    @Nullable String version();
}
