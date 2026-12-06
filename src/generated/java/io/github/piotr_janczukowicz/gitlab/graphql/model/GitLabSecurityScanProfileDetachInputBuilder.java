package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileDetachInputBuilder {

    private String clientMutationId;
    private String securityScanProfileId;
    private List<String> projectIds;
    private List<String> groupIds;

    private GitLabSecurityScanProfileDetachInputBuilder() {}

    public static GitLabSecurityScanProfileDetachInputBuilder builder() {
        return new GitLabSecurityScanProfileDetachInputBuilder();
    }

    public static GitLabSecurityScanProfileDetachInputBuilder builder(final GitLabSecurityScanProfileDetachInput from) {
        return new GitLabSecurityScanProfileDetachInputBuilder()
                .clientMutationId(from.clientMutationId())
                .securityScanProfileId(from.securityScanProfileId())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabSecurityScanProfileDetachInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityScanProfileDetachInputBuilder securityScanProfileId(final String securityScanProfileId) {
        this.securityScanProfileId = securityScanProfileId;
        return this;
    }

    public GitLabSecurityScanProfileDetachInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabSecurityScanProfileDetachInputBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabSecurityScanProfileDetachInput build() {
        return new GitLabSecurityScanProfileDetachInput(clientMutationId, securityScanProfileId, projectIds, groupIds);
    }
}
