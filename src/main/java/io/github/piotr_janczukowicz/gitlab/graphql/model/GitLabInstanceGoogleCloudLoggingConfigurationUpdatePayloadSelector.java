package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabInstanceGoogleCloudLoggingConfigurationUpdatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R instanceGoogleCloudLoggingConfiguration(
            Function<GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector, R> selection);
}
