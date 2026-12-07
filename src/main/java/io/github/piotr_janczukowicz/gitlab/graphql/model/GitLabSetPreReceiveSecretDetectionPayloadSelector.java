package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabSetPreReceiveSecretDetectionPayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    @Nullable Boolean preReceiveSecretDetectionEnabled();

    @Nullable Boolean secretPushProtectionEnabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> warnings();
}
