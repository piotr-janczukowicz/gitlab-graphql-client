package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector {

    String artifactRegistryImageUrl();

    @Nullable Instant buildTime();

    String digest();

    String image();

    @Nullable String imageSizeBytes();

    String location();

    @Nullable String mediaType();

    String name();

    String projectId();

    String repository();

    List<String> tags();

    @Nullable Instant updateTime();

    @Nullable Instant uploadTime();

    String uri();
}
