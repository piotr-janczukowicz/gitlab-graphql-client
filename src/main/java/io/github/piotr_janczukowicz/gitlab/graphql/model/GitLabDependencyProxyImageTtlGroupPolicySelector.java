package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabDependencyProxyImageTtlGroupPolicySelector {

    @Nullable Instant createdAt();

    boolean enabled();

    @Nullable Integer ttl();

    @Nullable Instant updatedAt();
}
