package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiSelfHostedModelSelector {

    @Nullable String apiToken();

    Instant createdAt();

    @Nullable String endpoint();

    <R extends @Nullable Object> Connection<R> featureSettings(
            Paging paging, Function<GitLabAiFeatureSettingSelector, R> selection);

    boolean hasApiToken();

    @Nullable String iamRole();

    String id();

    @Nullable String identifier();

    String model();

    String modelDisplayName();

    String name();

    GitLabAiSelfHostedModelProvider provider();

    GitLabAiSelfHostedModelReleaseState releaseState();

    @Nullable Instant updatedAt();
}
