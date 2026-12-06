package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabKasSelector {

    boolean enabled();

    @Nullable String externalK8sProxyUrl();

    @Nullable String externalUrl();

    @Nullable String version();
}
