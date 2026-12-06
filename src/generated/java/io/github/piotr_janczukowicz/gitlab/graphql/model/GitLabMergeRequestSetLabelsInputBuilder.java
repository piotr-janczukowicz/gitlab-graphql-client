package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestSetLabelsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> labelIds;
    private GitLabMutationOperationMode operationMode;

    private GitLabMergeRequestSetLabelsInputBuilder() {}

    public static GitLabMergeRequestSetLabelsInputBuilder builder() {
        return new GitLabMergeRequestSetLabelsInputBuilder();
    }

    public static GitLabMergeRequestSetLabelsInputBuilder builder(final GitLabMergeRequestSetLabelsInput from) {
        return new GitLabMergeRequestSetLabelsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .labelIds(from.labelIds())
                .operationMode(from.operationMode());
    }

    public GitLabMergeRequestSetLabelsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetLabelsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetLabelsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetLabelsInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabMergeRequestSetLabelsInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabMergeRequestSetLabelsInput build() {
        return new GitLabMergeRequestSetLabelsInput(clientMutationId, projectPath, iid, labelIds, operationMode);
    }
}
