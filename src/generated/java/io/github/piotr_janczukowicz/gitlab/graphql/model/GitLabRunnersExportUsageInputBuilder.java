package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabRunnersExportUsageInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private GitLabCiRunnerType runnerType;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Integer maxProjectCount;

    private GitLabRunnersExportUsageInputBuilder() {}

    public static GitLabRunnersExportUsageInputBuilder builder() {
        return new GitLabRunnersExportUsageInputBuilder();
    }

    public static GitLabRunnersExportUsageInputBuilder builder(final GitLabRunnersExportUsageInput from) {
        return new GitLabRunnersExportUsageInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .runnerType(from.runnerType())
                .fromDate(from.fromDate())
                .toDate(from.toDate())
                .maxProjectCount(from.maxProjectCount());
    }

    public GitLabRunnersExportUsageInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnersExportUsageInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabRunnersExportUsageInputBuilder runnerType(final GitLabCiRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabRunnersExportUsageInputBuilder fromDate(final LocalDate fromDate) {
        this.fromDate = fromDate;
        return this;
    }

    public GitLabRunnersExportUsageInputBuilder toDate(final LocalDate toDate) {
        this.toDate = toDate;
        return this;
    }

    public GitLabRunnersExportUsageInputBuilder maxProjectCount(final Integer maxProjectCount) {
        this.maxProjectCount = maxProjectCount;
        return this;
    }

    public GitLabRunnersExportUsageInput build() {
        return new GitLabRunnersExportUsageInput(clientMutationId, fullPath, runnerType, fromDate, toDate, maxProjectCount);
    }
}
