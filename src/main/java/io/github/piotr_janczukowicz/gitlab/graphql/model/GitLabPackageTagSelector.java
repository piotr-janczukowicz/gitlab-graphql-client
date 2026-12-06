package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabPackageTagSelector {

    Instant createdAt();

    String id();

    String name();

    Instant updatedAt();
}
