package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantGroupCountFilterBuilder {

    private String organizationId;

    private GitLabMergeRequestParticipantGroupCountFilterBuilder() {}

    public static GitLabMergeRequestParticipantGroupCountFilterBuilder builder() {
        return new GitLabMergeRequestParticipantGroupCountFilterBuilder();
    }

    public static GitLabMergeRequestParticipantGroupCountFilterBuilder builder(final GitLabMergeRequestParticipantGroupCountFilter from) {
        return new GitLabMergeRequestParticipantGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabMergeRequestParticipantGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabMergeRequestParticipantGroupCountFilter build() {
        return new GitLabMergeRequestParticipantGroupCountFilter(organizationId);
    }
}
