package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabBulkDestroyJobArtifactsPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable Integer destroyedCount();

    List<String> destroyedIds();

    List<String> errors();
}
