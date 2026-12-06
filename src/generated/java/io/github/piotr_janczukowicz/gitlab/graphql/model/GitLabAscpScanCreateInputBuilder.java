package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAscpScanCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String commitSha;
    private GitLabAscpScanType scanType;
    private String baseScanId;
    private String baseCommitSha;

    private GitLabAscpScanCreateInputBuilder() {}

    public static GitLabAscpScanCreateInputBuilder builder() {
        return new GitLabAscpScanCreateInputBuilder();
    }

    public static GitLabAscpScanCreateInputBuilder builder(final GitLabAscpScanCreateInput from) {
        return new GitLabAscpScanCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .commitSha(from.commitSha())
                .scanType(from.scanType())
                .baseScanId(from.baseScanId())
                .baseCommitSha(from.baseCommitSha());
    }

    public GitLabAscpScanCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAscpScanCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAscpScanCreateInputBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitLabAscpScanCreateInputBuilder scanType(final GitLabAscpScanType scanType) {
        this.scanType = scanType;
        return this;
    }

    public GitLabAscpScanCreateInputBuilder baseScanId(final String baseScanId) {
        this.baseScanId = baseScanId;
        return this;
    }

    public GitLabAscpScanCreateInputBuilder baseCommitSha(final String baseCommitSha) {
        this.baseCommitSha = baseCommitSha;
        return this;
    }

    public GitLabAscpScanCreateInput build() {
        return new GitLabAscpScanCreateInput(clientMutationId, projectPath, commitSha, scanType, baseScanId, baseCommitSha);
    }
}
