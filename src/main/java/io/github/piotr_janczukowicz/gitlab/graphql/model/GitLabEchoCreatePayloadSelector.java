package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabEchoCreatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> echoes();

    List<String> errors();
}
