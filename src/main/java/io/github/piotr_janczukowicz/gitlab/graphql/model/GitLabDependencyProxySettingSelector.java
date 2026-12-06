package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDependencyProxySettingSelector {

    boolean enabled();

    @Nullable String identity();
}
