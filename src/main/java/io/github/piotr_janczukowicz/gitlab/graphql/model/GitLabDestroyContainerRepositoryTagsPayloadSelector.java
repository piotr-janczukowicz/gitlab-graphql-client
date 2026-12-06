package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabDestroyContainerRepositoryTagsPayloadSelector {

    @Nullable String clientMutationId();

    List<String> deletedTagNames();

    List<String> errors();
}
