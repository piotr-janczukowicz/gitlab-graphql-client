package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabDependencyProxyBlobSelector {

    Instant createdAt();

    String fileName();

    String size();

    Instant updatedAt();
}
