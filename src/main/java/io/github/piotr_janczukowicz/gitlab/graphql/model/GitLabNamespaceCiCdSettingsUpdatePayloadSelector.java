package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabNamespaceCiCdSettingsUpdatePayloadSelector {

    <R extends @Nullable Object> R ciCdSettings(Function<GitLabNamespaceCiCdSettingSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();
}
