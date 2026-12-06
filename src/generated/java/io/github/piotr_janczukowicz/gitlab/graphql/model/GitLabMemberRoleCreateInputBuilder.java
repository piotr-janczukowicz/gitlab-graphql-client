package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMemberRoleCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private String name;
    private List<GitLabMemberRolePermission> permissions;
    private GitLabMemberRolesAccessLevel baseAccessLevel;
    private String groupPath;

    private GitLabMemberRoleCreateInputBuilder() {}

    public static GitLabMemberRoleCreateInputBuilder builder() {
        return new GitLabMemberRoleCreateInputBuilder();
    }

    public static GitLabMemberRoleCreateInputBuilder builder(final GitLabMemberRoleCreateInput from) {
        return new GitLabMemberRoleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .name(from.name())
                .permissions(from.permissions())
                .baseAccessLevel(from.baseAccessLevel())
                .groupPath(from.groupPath());
    }

    public GitLabMemberRoleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMemberRoleCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMemberRoleCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMemberRoleCreateInputBuilder permissions(final List<GitLabMemberRolePermission> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabMemberRoleCreateInputBuilder baseAccessLevel(final GitLabMemberRolesAccessLevel baseAccessLevel) {
        this.baseAccessLevel = baseAccessLevel;
        return this;
    }

    public GitLabMemberRoleCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabMemberRoleCreateInput build() {
        return new GitLabMemberRoleCreateInput(clientMutationId, description, name, permissions, baseAccessLevel, groupPath);
    }
}
