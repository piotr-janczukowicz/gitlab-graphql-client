package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClusterAgentUrlConfigurationCreateInputBuilder {

    private String clientMutationId;
    private String clusterAgentId;
    private String url;
    private String clientCert;
    private String clientKey;
    private String caCert;
    private String tlsHost;

    private GitLabClusterAgentUrlConfigurationCreateInputBuilder() {}

    public static GitLabClusterAgentUrlConfigurationCreateInputBuilder builder() {
        return new GitLabClusterAgentUrlConfigurationCreateInputBuilder();
    }

    public static GitLabClusterAgentUrlConfigurationCreateInputBuilder builder(final GitLabClusterAgentUrlConfigurationCreateInput from) {
        return new GitLabClusterAgentUrlConfigurationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .clusterAgentId(from.clusterAgentId())
                .url(from.url())
                .clientCert(from.clientCert())
                .clientKey(from.clientKey())
                .caCert(from.caCert())
                .tlsHost(from.tlsHost());
    }

    public GitLabClusterAgentUrlConfigurationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationCreateInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationCreateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationCreateInputBuilder clientCert(final String clientCert) {
        this.clientCert = clientCert;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationCreateInputBuilder clientKey(final String clientKey) {
        this.clientKey = clientKey;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationCreateInputBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationCreateInputBuilder tlsHost(final String tlsHost) {
        this.tlsHost = tlsHost;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationCreateInput build() {
        return new GitLabClusterAgentUrlConfigurationCreateInput(clientMutationId, clusterAgentId, url, clientCert, clientKey, caCert, tlsHost);
    }
}
