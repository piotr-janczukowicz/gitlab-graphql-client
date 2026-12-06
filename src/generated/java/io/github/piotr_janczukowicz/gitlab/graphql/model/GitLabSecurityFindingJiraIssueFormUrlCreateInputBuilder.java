package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder {

    private String clientMutationId;
    private String uuid;
    private String project;

    private GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder() {}

    public static GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder builder() {
        return new GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder();
    }

    public static GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder builder(final GitLabSecurityFindingJiraIssueFormUrlCreateInput from) {
        return new GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .uuid(from.uuid())
                .project(from.project());
    }

    public GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingJiraIssueFormUrlCreateInputBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabSecurityFindingJiraIssueFormUrlCreateInput build() {
        return new GitLabSecurityFindingJiraIssueFormUrlCreateInput(clientMutationId, uuid, project);
    }
}
