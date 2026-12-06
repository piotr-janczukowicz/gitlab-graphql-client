package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAscpComponentCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String title;
    private String subDirectory;
    private String description;
    private String expectedUserBehavior;
    private String scanId;

    private GitLabAscpComponentCreateInputBuilder() {}

    public static GitLabAscpComponentCreateInputBuilder builder() {
        return new GitLabAscpComponentCreateInputBuilder();
    }

    public static GitLabAscpComponentCreateInputBuilder builder(final GitLabAscpComponentCreateInput from) {
        return new GitLabAscpComponentCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .title(from.title())
                .subDirectory(from.subDirectory())
                .description(from.description())
                .expectedUserBehavior(from.expectedUserBehavior())
                .scanId(from.scanId());
    }

    public GitLabAscpComponentCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAscpComponentCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAscpComponentCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabAscpComponentCreateInputBuilder subDirectory(final String subDirectory) {
        this.subDirectory = subDirectory;
        return this;
    }

    public GitLabAscpComponentCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAscpComponentCreateInputBuilder expectedUserBehavior(final String expectedUserBehavior) {
        this.expectedUserBehavior = expectedUserBehavior;
        return this;
    }

    public GitLabAscpComponentCreateInputBuilder scanId(final String scanId) {
        this.scanId = scanId;
        return this;
    }

    public GitLabAscpComponentCreateInput build() {
        return new GitLabAscpComponentCreateInput(clientMutationId, projectPath, title, subDirectory, description, expectedUserBehavior, scanId);
    }
}
