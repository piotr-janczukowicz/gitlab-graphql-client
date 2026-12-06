package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabNamespaceClusterAgentMappingSelector {

    String clusterAgentId();

    Instant createdAt();

    String creatorId();

    String id();

    String namespaceId();

    Instant updatedAt();
}
