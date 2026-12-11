package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiCatalogSoftwareFactoryVersionSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R configuration(
            Function<GitLabAiCatalogSoftwareFactoryConfigurationSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String definition();

    boolean deprecated();

    @Nullable String humanVersionName();

    String id();

    <R extends @Nullable Object> R item(Function<GitLabAiCatalogItemSelector, R> selection);

    boolean released();

    @Nullable Instant releasedAt();

    Instant updatedAt();

    @Nullable String versionName();
}
