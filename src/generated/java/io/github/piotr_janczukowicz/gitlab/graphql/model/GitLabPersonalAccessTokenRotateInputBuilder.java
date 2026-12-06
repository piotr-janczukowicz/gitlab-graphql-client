package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabPersonalAccessTokenRotateInputBuilder {

    private String clientMutationId;
    private String id;
    private LocalDate expiresAt;

    private GitLabPersonalAccessTokenRotateInputBuilder() {}

    public static GitLabPersonalAccessTokenRotateInputBuilder builder() {
        return new GitLabPersonalAccessTokenRotateInputBuilder();
    }

    public static GitLabPersonalAccessTokenRotateInputBuilder builder(final GitLabPersonalAccessTokenRotateInput from) {
        return new GitLabPersonalAccessTokenRotateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .expiresAt(from.expiresAt());
    }

    public GitLabPersonalAccessTokenRotateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPersonalAccessTokenRotateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPersonalAccessTokenRotateInputBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPersonalAccessTokenRotateInput build() {
        return new GitLabPersonalAccessTokenRotateInput(clientMutationId, id, expiresAt);
    }
}
