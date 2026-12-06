package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingExternalIssueLinkCreateInputBuilder {

    private String clientMutationId;
    private String uuid;
    private GitLabVulnerabilityExternalIssueLinkType linkType;
    private String project;
    private GitLabVulnerabilityExternalIssueLinkExternalTracker externalTracker;

    private GitLabSecurityFindingExternalIssueLinkCreateInputBuilder() {}

    public static GitLabSecurityFindingExternalIssueLinkCreateInputBuilder builder() {
        return new GitLabSecurityFindingExternalIssueLinkCreateInputBuilder();
    }

    public static GitLabSecurityFindingExternalIssueLinkCreateInputBuilder builder(final GitLabSecurityFindingExternalIssueLinkCreateInput from) {
        return new GitLabSecurityFindingExternalIssueLinkCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .uuid(from.uuid())
                .linkType(from.linkType())
                .project(from.project())
                .externalTracker(from.externalTracker());
    }

    public GitLabSecurityFindingExternalIssueLinkCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingExternalIssueLinkCreateInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingExternalIssueLinkCreateInputBuilder linkType(final GitLabVulnerabilityExternalIssueLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabSecurityFindingExternalIssueLinkCreateInputBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabSecurityFindingExternalIssueLinkCreateInputBuilder externalTracker(final GitLabVulnerabilityExternalIssueLinkExternalTracker externalTracker) {
        this.externalTracker = externalTracker;
        return this;
    }

    public GitLabSecurityFindingExternalIssueLinkCreateInput build() {
        return new GitLabSecurityFindingExternalIssueLinkCreateInput(clientMutationId, uuid, linkType, project, externalTracker);
    }
}
