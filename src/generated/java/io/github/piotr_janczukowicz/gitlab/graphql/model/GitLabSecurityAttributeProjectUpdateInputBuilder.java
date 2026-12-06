package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityAttributeProjectUpdateInputBuilder {

    private String clientMutationId;
    private String projectId;
    private List<String> addAttributeIds;
    private List<String> removeAttributeIds;

    private GitLabSecurityAttributeProjectUpdateInputBuilder() {}

    public static GitLabSecurityAttributeProjectUpdateInputBuilder builder() {
        return new GitLabSecurityAttributeProjectUpdateInputBuilder();
    }

    public static GitLabSecurityAttributeProjectUpdateInputBuilder builder(final GitLabSecurityAttributeProjectUpdateInput from) {
        return new GitLabSecurityAttributeProjectUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .addAttributeIds(from.addAttributeIds())
                .removeAttributeIds(from.removeAttributeIds());
    }

    public GitLabSecurityAttributeProjectUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityAttributeProjectUpdateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabSecurityAttributeProjectUpdateInputBuilder addAttributeIds(final List<String> addAttributeIds) {
        this.addAttributeIds = addAttributeIds;
        return this;
    }

    public GitLabSecurityAttributeProjectUpdateInputBuilder removeAttributeIds(final List<String> removeAttributeIds) {
        this.removeAttributeIds = removeAttributeIds;
        return this;
    }

    public GitLabSecurityAttributeProjectUpdateInput build() {
        return new GitLabSecurityAttributeProjectUpdateInput(clientMutationId, projectId, addAttributeIds, removeAttributeIds);
    }
}
