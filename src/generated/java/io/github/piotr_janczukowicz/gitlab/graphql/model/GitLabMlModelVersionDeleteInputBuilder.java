package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelVersionDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMlModelVersionDeleteInputBuilder() {}

    public static GitLabMlModelVersionDeleteInputBuilder builder() {
        return new GitLabMlModelVersionDeleteInputBuilder();
    }

    public static GitLabMlModelVersionDeleteInputBuilder builder(final GitLabMlModelVersionDeleteInput from) {
        return new GitLabMlModelVersionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMlModelVersionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMlModelVersionDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMlModelVersionDeleteInput build() {
        return new GitLabMlModelVersionDeleteInput(clientMutationId, id);
    }
}
