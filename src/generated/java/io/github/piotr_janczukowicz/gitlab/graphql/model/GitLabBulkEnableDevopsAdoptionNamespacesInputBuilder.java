package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder {

    private String clientMutationId;
    private List<String> namespaceIds;
    private String displayNamespaceId;

    private GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder() {}

    public static GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder builder() {
        return new GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder();
    }

    public static GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder builder(final GitLabBulkEnableDevopsAdoptionNamespacesInput from) {
        return new GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceIds(from.namespaceIds())
                .displayNamespaceId(from.displayNamespaceId());
    }

    public GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder namespaceIds(final List<String> namespaceIds) {
        this.namespaceIds = namespaceIds;
        return this;
    }

    public GitLabBulkEnableDevopsAdoptionNamespacesInputBuilder displayNamespaceId(final String displayNamespaceId) {
        this.displayNamespaceId = displayNamespaceId;
        return this;
    }

    public GitLabBulkEnableDevopsAdoptionNamespacesInput build() {
        return new GitLabBulkEnableDevopsAdoptionNamespacesInput(clientMutationId, namespaceIds, displayNamespaceId);
    }
}
