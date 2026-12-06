package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabRunnerCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private String maintenanceNote;
    private Integer maximumTimeout;
    private GitLabCiRunnerAccessLevel accessLevel;
    private Boolean paused;
    private Boolean locked;
    private Boolean runUntagged;
    private List<String> tagList;
    private GitLabCiRunnerType runnerType;
    private String groupId;
    private String projectId;
    private Double publicProjectsMinutesCostFactor;
    private Double privateProjectsMinutesCostFactor;
    private Instant tokenExpiresAt;
    private Instant tokenRotationDeadline;

    private GitLabRunnerCreateInputBuilder() {}

    public static GitLabRunnerCreateInputBuilder builder() {
        return new GitLabRunnerCreateInputBuilder();
    }

    public static GitLabRunnerCreateInputBuilder builder(final GitLabRunnerCreateInput from) {
        return new GitLabRunnerCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .maintenanceNote(from.maintenanceNote())
                .maximumTimeout(from.maximumTimeout())
                .accessLevel(from.accessLevel())
                .paused(from.paused())
                .locked(from.locked())
                .runUntagged(from.runUntagged())
                .tagList(from.tagList())
                .runnerType(from.runnerType())
                .groupId(from.groupId())
                .projectId(from.projectId())
                .publicProjectsMinutesCostFactor(from.publicProjectsMinutesCostFactor())
                .privateProjectsMinutesCostFactor(from.privateProjectsMinutesCostFactor())
                .tokenExpiresAt(from.tokenExpiresAt())
                .tokenRotationDeadline(from.tokenRotationDeadline());
    }

    public GitLabRunnerCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnerCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabRunnerCreateInputBuilder maintenanceNote(final String maintenanceNote) {
        this.maintenanceNote = maintenanceNote;
        return this;
    }

    public GitLabRunnerCreateInputBuilder maximumTimeout(final Integer maximumTimeout) {
        this.maximumTimeout = maximumTimeout;
        return this;
    }

    public GitLabRunnerCreateInputBuilder accessLevel(final GitLabCiRunnerAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabRunnerCreateInputBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabRunnerCreateInputBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabRunnerCreateInputBuilder runUntagged(final Boolean runUntagged) {
        this.runUntagged = runUntagged;
        return this;
    }

    public GitLabRunnerCreateInputBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabRunnerCreateInputBuilder runnerType(final GitLabCiRunnerType runnerType) {
        this.runnerType = runnerType;
        return this;
    }

    public GitLabRunnerCreateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabRunnerCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabRunnerCreateInputBuilder publicProjectsMinutesCostFactor(final Double publicProjectsMinutesCostFactor) {
        this.publicProjectsMinutesCostFactor = publicProjectsMinutesCostFactor;
        return this;
    }

    public GitLabRunnerCreateInputBuilder privateProjectsMinutesCostFactor(final Double privateProjectsMinutesCostFactor) {
        this.privateProjectsMinutesCostFactor = privateProjectsMinutesCostFactor;
        return this;
    }

    public GitLabRunnerCreateInputBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitLabRunnerCreateInputBuilder tokenRotationDeadline(final Instant tokenRotationDeadline) {
        this.tokenRotationDeadline = tokenRotationDeadline;
        return this;
    }

    public GitLabRunnerCreateInput build() {
        return new GitLabRunnerCreateInput(clientMutationId, description, maintenanceNote, maximumTimeout, accessLevel, paused, locked, runUntagged, tagList, runnerType, groupId, projectId, publicProjectsMinutesCostFactor, privateProjectsMinutesCostFactor, tokenExpiresAt, tokenRotationDeadline);
    }
}
