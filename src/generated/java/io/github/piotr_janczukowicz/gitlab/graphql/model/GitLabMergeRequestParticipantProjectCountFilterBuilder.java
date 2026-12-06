package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantProjectCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestParticipantProjectCountFilterBuilder() {}

    public static GitLabMergeRequestParticipantProjectCountFilterBuilder builder() {
        return new GitLabMergeRequestParticipantProjectCountFilterBuilder();
    }

    public static GitLabMergeRequestParticipantProjectCountFilterBuilder builder(final GitLabMergeRequestParticipantProjectCountFilter from) {
        return new GitLabMergeRequestParticipantProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestParticipantProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestParticipantProjectCountFilter build() {
        return new GitLabMergeRequestParticipantProjectCountFilter(organizationId);
    }
}
