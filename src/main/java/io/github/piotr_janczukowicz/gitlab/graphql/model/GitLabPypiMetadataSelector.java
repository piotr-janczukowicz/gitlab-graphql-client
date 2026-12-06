package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPypiMetadataSelector {

    @Nullable String authorEmail();

    @Nullable String description();

    @Nullable String descriptionContentType();

    String id();

    @Nullable String keywords();

    @Nullable String metadataVersion();

    @Nullable String requiredPython();

    @Nullable String summary();
}
