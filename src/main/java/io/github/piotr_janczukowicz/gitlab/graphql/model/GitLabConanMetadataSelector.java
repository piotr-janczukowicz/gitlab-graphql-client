package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabConanMetadataSelector {

    Instant createdAt();

    String id();

    String packageChannel();

    String packageUsername();

    String recipe();

    String recipePath();

    Instant updatedAt();
}
