package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabAuditEventsAmazonS3ConfigurationCreatePayloadSelector {

    <R extends @Nullable Object> @Nullable R amazonS3Configuration(
            Function<GitLabAmazonS3ConfigurationTypeSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();
}
