package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityCategoryDestroyPayloadSelector {

    @Nullable String clientMutationId();

    List<String> deletedAttributesGid();

    @Nullable String deletedCategoryGid();

    List<String> errors();
}
