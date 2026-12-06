package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabSetGroupSecretPushProtectionPayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();
}
