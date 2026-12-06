package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityRefsTrackInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private List<GitLabSecurityRefInput> refs;

    private GitLabSecurityRefsTrackInputBuilder() {}

    public static GitLabSecurityRefsTrackInputBuilder builder() {
        return new GitLabSecurityRefsTrackInputBuilder();
    }

    public static GitLabSecurityRefsTrackInputBuilder builder(final GitLabSecurityRefsTrackInput from) {
        return new GitLabSecurityRefsTrackInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .refs(from.refs());
    }

    public GitLabSecurityRefsTrackInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityRefsTrackInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityRefsTrackInputBuilder refs(final List<GitLabSecurityRefInput> refs) {
        this.refs = refs;
        return this;
    }

    public GitLabSecurityRefsTrackInput build() {
        return new GitLabSecurityRefsTrackInput(clientMutationId, projectPath, refs);
    }
}
