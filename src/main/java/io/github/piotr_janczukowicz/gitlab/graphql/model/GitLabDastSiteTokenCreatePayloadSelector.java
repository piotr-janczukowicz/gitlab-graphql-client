package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabDastSiteTokenCreatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    @Nullable String id();

    @Nullable GitLabDastSiteProfileValidationStatusEnum status();

    @Nullable String token();
}
