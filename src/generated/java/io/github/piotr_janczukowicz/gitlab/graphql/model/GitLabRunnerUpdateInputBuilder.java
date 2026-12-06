package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabRunnerUpdateInputBuilder {

    private String clientMutationId;
    private String description;
    private String maintenanceNote;
    private Integer maximumTimeout;
    private GitLabCiRunnerAccessLevel accessLevel;
    private Boolean paused;
    private Boolean locked;
    private Boolean runUntagged;
    private List<String> tagList;
    private String id;
    private Boolean active;
    private List<String> associatedProjects;
    private Double publicProjectsMinutesCostFactor;
    private Double privateProjectsMinutesCostFactor;

    private GitLabRunnerUpdateInputBuilder() {}

    public static GitLabRunnerUpdateInputBuilder builder() {
        return new GitLabRunnerUpdateInputBuilder();
    }

    public static GitLabRunnerUpdateInputBuilder builder(final GitLabRunnerUpdateInput from) {
        return new GitLabRunnerUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .maintenanceNote(from.maintenanceNote())
                .maximumTimeout(from.maximumTimeout())
                .accessLevel(from.accessLevel())
                .paused(from.paused())
                .locked(from.locked())
                .runUntagged(from.runUntagged())
                .tagList(from.tagList())
                .id(from.id())
                .active(from.active())
                .associatedProjects(from.associatedProjects())
                .publicProjectsMinutesCostFactor(from.publicProjectsMinutesCostFactor())
                .privateProjectsMinutesCostFactor(from.privateProjectsMinutesCostFactor());
    }

    public GitLabRunnerUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder maintenanceNote(final String maintenanceNote) {
        this.maintenanceNote = maintenanceNote;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder maximumTimeout(final Integer maximumTimeout) {
        this.maximumTimeout = maximumTimeout;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder accessLevel(final GitLabCiRunnerAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder runUntagged(final Boolean runUntagged) {
        this.runUntagged = runUntagged;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder associatedProjects(final List<String> associatedProjects) {
        this.associatedProjects = associatedProjects;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder publicProjectsMinutesCostFactor(final Double publicProjectsMinutesCostFactor) {
        this.publicProjectsMinutesCostFactor = publicProjectsMinutesCostFactor;
        return this;
    }

    public GitLabRunnerUpdateInputBuilder privateProjectsMinutesCostFactor(final Double privateProjectsMinutesCostFactor) {
        this.privateProjectsMinutesCostFactor = privateProjectsMinutesCostFactor;
        return this;
    }

    public GitLabRunnerUpdateInput build() {
        return new GitLabRunnerUpdateInput(clientMutationId, description, maintenanceNote, maximumTimeout, accessLevel, paused, locked, runUntagged, tagList, id, active, associatedProjects, publicProjectsMinutesCostFactor, privateProjectsMinutesCostFactor);
    }
}
