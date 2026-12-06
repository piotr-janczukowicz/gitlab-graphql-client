package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMetadataSelector {

    boolean enterprise();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> featureFlags(
            List<String> names, Function<GitLabInstanceFeatureFlagSelector, R> selection);

    <R extends @Nullable Object> R kas(Function<GitLabKasSelector, R> selection);

    @Nullable String plan();

    String revision();

    String version();
}
