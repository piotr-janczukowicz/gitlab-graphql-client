package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabClusterAgentUrlConfigurationSelector {

    @Nullable String caCert();

    @Nullable String clientCert();

    <R extends @Nullable Object> @Nullable R clusterAgent(Function<GitLabClusterAgentSelector, R> selection);

    String id();

    @Nullable String publicKey();

    @Nullable String tlsHost();

    @Nullable String url();
}
