package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabDependencyProxyManifestSelector {

    Instant createdAt();

    String digest();

    String fileName();

    String id();

    String imageName();

    String size();

    GitLabDependencyProxyManifestStatus status();

    Instant updatedAt();
}
