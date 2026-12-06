package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabDestroyPackagesPayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();
}
