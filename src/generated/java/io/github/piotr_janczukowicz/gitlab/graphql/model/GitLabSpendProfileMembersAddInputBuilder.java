package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSpendProfileMembersAddInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String organizationId;
    private String id;
    private List<String> userIds;
    private Boolean moveFromOtherProfiles;

    private GitLabSpendProfileMembersAddInputBuilder() {}

    public static GitLabSpendProfileMembersAddInputBuilder builder() {
        return new GitLabSpendProfileMembersAddInputBuilder();
    }

    public static GitLabSpendProfileMembersAddInputBuilder builder(final GitLabSpendProfileMembersAddInput from) {
        return new GitLabSpendProfileMembersAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId())
                .id(from.id())
                .userIds(from.userIds())
                .moveFromOtherProfiles(from.moveFromOtherProfiles());
    }

    public GitLabSpendProfileMembersAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSpendProfileMembersAddInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSpendProfileMembersAddInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabSpendProfileMembersAddInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSpendProfileMembersAddInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabSpendProfileMembersAddInputBuilder moveFromOtherProfiles(final Boolean moveFromOtherProfiles) {
        this.moveFromOtherProfiles = moveFromOtherProfiles;
        return this;
    }

    public GitLabSpendProfileMembersAddInput build() {
        return new GitLabSpendProfileMembersAddInput(clientMutationId, namespacePath, organizationId, id, userIds, moveFromOtherProfiles);
    }
}
