package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabIssueSetCrmContactsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> contactIds;
    private GitLabMutationOperationMode operationMode;

    private GitLabIssueSetCrmContactsInputBuilder() {}

    public static GitLabIssueSetCrmContactsInputBuilder builder() {
        return new GitLabIssueSetCrmContactsInputBuilder();
    }

    public static GitLabIssueSetCrmContactsInputBuilder builder(final GitLabIssueSetCrmContactsInput from) {
        return new GitLabIssueSetCrmContactsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .contactIds(from.contactIds())
                .operationMode(from.operationMode());
    }

    public GitLabIssueSetCrmContactsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetCrmContactsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetCrmContactsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetCrmContactsInputBuilder contactIds(final List<String> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabIssueSetCrmContactsInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabIssueSetCrmContactsInput build() {
        return new GitLabIssueSetCrmContactsInput(clientMutationId, projectPath, iid, contactIds, operationMode);
    }
}
