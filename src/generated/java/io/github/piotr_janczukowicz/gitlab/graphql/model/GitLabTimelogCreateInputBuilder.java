package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabTimelogCreateInputBuilder {

    private String clientMutationId;
    private String timeSpent;
    private Instant spentAt;
    private String summary;
    private String issuableId;

    private GitLabTimelogCreateInputBuilder() {}

    public static GitLabTimelogCreateInputBuilder builder() {
        return new GitLabTimelogCreateInputBuilder();
    }

    public static GitLabTimelogCreateInputBuilder builder(final GitLabTimelogCreateInput from) {
        return new GitLabTimelogCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .timeSpent(from.timeSpent())
                .spentAt(from.spentAt())
                .summary(from.summary())
                .issuableId(from.issuableId());
    }

    public GitLabTimelogCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelogCreateInputBuilder timeSpent(final String timeSpent) {
        this.timeSpent = timeSpent;
        return this;
    }

    public GitLabTimelogCreateInputBuilder spentAt(final Instant spentAt) {
        this.spentAt = spentAt;
        return this;
    }

    public GitLabTimelogCreateInputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabTimelogCreateInputBuilder issuableId(final String issuableId) {
        this.issuableId = issuableId;
        return this;
    }

    public GitLabTimelogCreateInput build() {
        return new GitLabTimelogCreateInput(clientMutationId, timeSpent, spentAt, summary, issuableId);
    }
}
