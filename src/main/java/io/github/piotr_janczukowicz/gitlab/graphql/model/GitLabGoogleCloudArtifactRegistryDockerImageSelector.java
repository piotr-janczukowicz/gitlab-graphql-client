package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabGoogleCloudArtifactRegistryDockerImageSelector {

    String digest();

    String image();

    String name();

    List<String> tags();

    @Nullable Instant updateTime();

    @Nullable Instant uploadTime();

    String uri();
}
