package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabDastProfileDeletePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();
}
