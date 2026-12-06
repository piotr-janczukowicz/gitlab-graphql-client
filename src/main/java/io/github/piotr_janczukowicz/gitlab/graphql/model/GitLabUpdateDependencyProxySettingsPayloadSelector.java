package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUpdateDependencyProxySettingsPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R dependencyProxySetting(
            Function<GitLabDependencyProxySettingSelector, R> selection);

    List<String> errors();
}
