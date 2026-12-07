package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabUpdateIssueInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String description;
    private LocalDate dueDate;
    private Boolean confidential;
    private Boolean locked;
    private GitLabIssueType type;
    private Integer lockVersion;
    private String title;
    private OptionalNull<String> milestoneId;
    private List<String> addLabelIds;
    private List<String> removeLabelIds;
    private List<String> labelIds;
    private GitLabIssueStateEvent stateEvent;
    private OptionalNull<String> timeEstimate;
    private GitLabHealthStatus healthStatus;
    private Integer weight;
    private OptionalNull<String> epicId;

    private GitLabUpdateIssueInputBuilder() {}

    public static GitLabUpdateIssueInputBuilder builder() {
        return new GitLabUpdateIssueInputBuilder();
    }

    public static GitLabUpdateIssueInputBuilder builder(final GitLabUpdateIssueInput from) {
        return new GitLabUpdateIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .description(from.description())
                .dueDate(from.dueDate())
                .confidential(from.confidential())
                .locked(from.locked())
                .type(from.type())
                .lockVersion(from.lockVersion())
                .title(from.title())
                .milestoneId(from.milestoneId())
                .addLabelIds(from.addLabelIds())
                .removeLabelIds(from.removeLabelIds())
                .labelIds(from.labelIds())
                .stateEvent(from.stateEvent())
                .timeEstimate(from.timeEstimate())
                .healthStatus(from.healthStatus())
                .weight(from.weight())
                .epicId(from.epicId());
    }

    public GitLabUpdateIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateIssueInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUpdateIssueInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabUpdateIssueInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUpdateIssueInputBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabUpdateIssueInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabUpdateIssueInputBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUpdateIssueInputBuilder type(final GitLabIssueType type) {
        this.type = type;
        return this;
    }

    public GitLabUpdateIssueInputBuilder lockVersion(final Integer lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }

    public GitLabUpdateIssueInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabUpdateIssueInputBuilder milestoneId(final OptionalNull<String> milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabUpdateIssueInputBuilder addLabelIds(final List<String> addLabelIds) {
        this.addLabelIds = addLabelIds;
        return this;
    }

    public GitLabUpdateIssueInputBuilder removeLabelIds(final List<String> removeLabelIds) {
        this.removeLabelIds = removeLabelIds;
        return this;
    }

    public GitLabUpdateIssueInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabUpdateIssueInputBuilder stateEvent(final GitLabIssueStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabUpdateIssueInputBuilder timeEstimate(final OptionalNull<String> timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabUpdateIssueInputBuilder healthStatus(final GitLabHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabUpdateIssueInputBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabUpdateIssueInputBuilder epicId(final OptionalNull<String> epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabUpdateIssueInput build() {
        return new GitLabUpdateIssueInput(clientMutationId, projectPath, iid, description, dueDate, confidential, locked, type, lockVersion, title, milestoneId, addLabelIds, removeLabelIds, labelIds, stateEvent, timeEstimate, healthStatus, weight, epicId);
    }
}
