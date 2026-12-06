package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabSetContainerScanningForRegistryPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable Boolean containerScanningForRegistryEnabled();

    List<String> errors();
}
