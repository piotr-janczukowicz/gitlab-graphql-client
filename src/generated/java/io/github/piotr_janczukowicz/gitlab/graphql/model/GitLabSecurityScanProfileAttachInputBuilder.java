package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileAttachInputBuilder {

    private String clientMutationId;
    private String securityScanProfileId;
    private List<String> projectIds;
    private List<String> groupIds;
    private GitLabSecurityScanProfileAttachMode mode;

    private GitLabSecurityScanProfileAttachInputBuilder() {}

    public static GitLabSecurityScanProfileAttachInputBuilder builder() {
        return new GitLabSecurityScanProfileAttachInputBuilder();
    }

    public static GitLabSecurityScanProfileAttachInputBuilder builder(final GitLabSecurityScanProfileAttachInput from) {
        return new GitLabSecurityScanProfileAttachInputBuilder()
                .clientMutationId(from.clientMutationId())
                .securityScanProfileId(from.securityScanProfileId())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds())
                .mode(from.mode());
    }

    public GitLabSecurityScanProfileAttachInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityScanProfileAttachInputBuilder securityScanProfileId(final String securityScanProfileId) {
        this.securityScanProfileId = securityScanProfileId;
        return this;
    }

    public GitLabSecurityScanProfileAttachInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabSecurityScanProfileAttachInputBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabSecurityScanProfileAttachInputBuilder mode(final GitLabSecurityScanProfileAttachMode mode) {
        this.mode = mode;
        return this;
    }

    public GitLabSecurityScanProfileAttachInput build() {
        return new GitLabSecurityScanProfileAttachInput(clientMutationId, securityScanProfileId, projectIds, groupIds, mode);
    }
}
