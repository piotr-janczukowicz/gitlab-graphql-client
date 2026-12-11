package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSpendProfileMembersRemoveInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String organizationId;
    private String id;
    private List<String> userIds;

    private GitLabSpendProfileMembersRemoveInputBuilder() {}

    public static GitLabSpendProfileMembersRemoveInputBuilder builder() {
        return new GitLabSpendProfileMembersRemoveInputBuilder();
    }

    public static GitLabSpendProfileMembersRemoveInputBuilder builder(final GitLabSpendProfileMembersRemoveInput from) {
        return new GitLabSpendProfileMembersRemoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId())
                .id(from.id())
                .userIds(from.userIds());
    }

    public GitLabSpendProfileMembersRemoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSpendProfileMembersRemoveInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSpendProfileMembersRemoveInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSpendProfileMembersRemoveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSpendProfileMembersRemoveInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabSpendProfileMembersRemoveInput build() {
        return new GitLabSpendProfileMembersRemoveInput(clientMutationId, namespacePath, organizationId, id, userIds);
    }
}
