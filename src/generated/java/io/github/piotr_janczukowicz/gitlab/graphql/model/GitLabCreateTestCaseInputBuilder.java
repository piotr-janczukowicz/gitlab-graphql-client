package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCreateTestCaseInputBuilder {

    private String clientMutationId;
    private String title;
    private String description;
    private List<String> labelIds;
    private String projectPath;
    private Boolean confidential;

    private GitLabCreateTestCaseInputBuilder() {}

    public static GitLabCreateTestCaseInputBuilder builder() {
        return new GitLabCreateTestCaseInputBuilder();
    }

    public static GitLabCreateTestCaseInputBuilder builder(final GitLabCreateTestCaseInput from) {
        return new GitLabCreateTestCaseInputBuilder()
                .clientMutationId(from.clientMutationId())
                .title(from.title())
                .description(from.description())
                .labelIds(from.labelIds())
                .projectPath(from.projectPath())
                .confidential(from.confidential());
    }

    public GitLabCreateTestCaseInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateTestCaseInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCreateTestCaseInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateTestCaseInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabCreateTestCaseInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateTestCaseInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabCreateTestCaseInput build() {
        return new GitLabCreateTestCaseInput(clientMutationId, title, description, labelIds, projectPath, confidential);
    }
}
