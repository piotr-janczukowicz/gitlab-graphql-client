package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestParticipantWorkspacesFilterBuilder {

    private List<String> ids;
    private List<String> projectIds;
    private List<String> actualStates;
    private List<String> agentIds;
    private List<String> includeActualStates;

    private GitLabMergeRequestParticipantWorkspacesFilterBuilder() {}

    public static GitLabMergeRequestParticipantWorkspacesFilterBuilder builder() {
        return new GitLabMergeRequestParticipantWorkspacesFilterBuilder();
    }

    public static GitLabMergeRequestParticipantWorkspacesFilterBuilder builder(final GitLabMergeRequestParticipantWorkspacesFilter from) {
        return new GitLabMergeRequestParticipantWorkspacesFilterBuilder()
                .ids(from.ids())
                .projectIds(from.projectIds())
                .actualStates(from.actualStates())
                .agentIds(from.agentIds())
                .includeActualStates(from.includeActualStates());
    }

    public GitLabMergeRequestParticipantWorkspacesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestParticipantWorkspacesFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabMergeRequestParticipantWorkspacesFilterBuilder actualStates(final List<String> actualStates) {
        this.actualStates = actualStates;
        return this;
    }

    public GitLabMergeRequestParticipantWorkspacesFilterBuilder agentIds(final List<String> agentIds) {
        this.agentIds = agentIds;
        return this;
    }

    public GitLabMergeRequestParticipantWorkspacesFilterBuilder includeActualStates(final List<String> includeActualStates) {
        this.includeActualStates = includeActualStates;
        return this;
    }

    public GitLabMergeRequestParticipantWorkspacesFilter build() {
        return new GitLabMergeRequestParticipantWorkspacesFilter(ids, projectIds, actualStates, agentIds, includeActualStates);
    }
}
