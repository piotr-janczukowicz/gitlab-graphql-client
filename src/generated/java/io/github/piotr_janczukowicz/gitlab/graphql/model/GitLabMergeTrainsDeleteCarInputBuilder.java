package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeTrainsDeleteCarInputBuilder {

    private String clientMutationId;
    private String carId;

    private GitLabMergeTrainsDeleteCarInputBuilder() {}

    public static GitLabMergeTrainsDeleteCarInputBuilder builder() {
        return new GitLabMergeTrainsDeleteCarInputBuilder();
    }

    public static GitLabMergeTrainsDeleteCarInputBuilder builder(final GitLabMergeTrainsDeleteCarInput from) {
        return new GitLabMergeTrainsDeleteCarInputBuilder()
                .clientMutationId(from.clientMutationId())
                .carId(from.carId());
    }

    public GitLabMergeTrainsDeleteCarInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeTrainsDeleteCarInputBuilder carId(final String carId) {
        this.carId = carId;
        return this;
    }

    public GitLabMergeTrainsDeleteCarInput build() {
        return new GitLabMergeTrainsDeleteCarInput(clientMutationId, carId);
    }
}
