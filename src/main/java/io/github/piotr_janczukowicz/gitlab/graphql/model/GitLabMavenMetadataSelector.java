package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabMavenMetadataSelector {

    String appGroup();

    String appName();

    @Nullable String appVersion();

    Instant createdAt();

    String id();

    String path();

    Instant updatedAt();
}
