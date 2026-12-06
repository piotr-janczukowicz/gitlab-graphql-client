package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityAttributeDestroyPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String deletedAttributeGid();

    List<String> errors();
}
