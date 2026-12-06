package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDependencyProxyPackagesSettingSelector {

    boolean enabled();

    @Nullable String mavenExternalRegistryUrl();

    @Nullable String mavenExternalRegistryUsername();
}
