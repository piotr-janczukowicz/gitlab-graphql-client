package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDisableDevopsAdoptionNamespaceInputBuilder {

    private String clientMutationId;
    private List<String> id;

    private GitLabDisableDevopsAdoptionNamespaceInputBuilder() {}

    public static GitLabDisableDevopsAdoptionNamespaceInputBuilder builder() {
        return new GitLabDisableDevopsAdoptionNamespaceInputBuilder();
    }

    public static GitLabDisableDevopsAdoptionNamespaceInputBuilder builder(final GitLabDisableDevopsAdoptionNamespaceInput from) {
        return new GitLabDisableDevopsAdoptionNamespaceInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDisableDevopsAdoptionNamespaceInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDisableDevopsAdoptionNamespaceInputBuilder id(final List<String> id) {
        this.id = id;
        return this;
    }

    public GitLabDisableDevopsAdoptionNamespaceInput build() {
        return new GitLabDisableDevopsAdoptionNamespaceInput(clientMutationId, id);
    }
}
