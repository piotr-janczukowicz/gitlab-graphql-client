package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabVulnerableKubernetesResourceSelector {

    <R extends @Nullable Object> @Nullable R agent(Function<GitLabClusterAgentSelector, R> selection);

    @Nullable String clusterId();

    String containerName();

    String kind();

    String name();

    String namespace();
}
