package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabCreateIssueInputBuilder {

    private String clientMutationId;
    private String description;
    private LocalDate dueDate;
    private Boolean confidential;
    private Boolean locked;
    private GitLabIssueType type;
    private String projectPath;
    private Integer iid;
    private String title;
    private String milestoneId;
    private List<String> labels;
    private List<String> labelIds;
    private Instant createdAt;
    private String mergeRequestToResolveDiscussionsOf;
    private String discussionToResolve;
    private List<String> assigneeIds;
    private String moveBeforeId;
    private String moveAfterId;
    private GitLabHealthStatus healthStatus;
    private Integer weight;
    private String epicId;
    private String iterationId;
    private GitLabIssueCreationIterationWildcardId iterationWildcardId;
    private String iterationCadenceId;
    private String statusId;

    private GitLabCreateIssueInputBuilder() {}

    public static GitLabCreateIssueInputBuilder builder() {
        return new GitLabCreateIssueInputBuilder();
    }

    public static GitLabCreateIssueInputBuilder builder(final GitLabCreateIssueInput from) {
        return new GitLabCreateIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .dueDate(from.dueDate())
                .confidential(from.confidential())
                .locked(from.locked())
                .type(from.type())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .title(from.title())
                .milestoneId(from.milestoneId())
                .labels(from.labels())
                .labelIds(from.labelIds())
                .createdAt(from.createdAt())
                .mergeRequestToResolveDiscussionsOf(from.mergeRequestToResolveDiscussionsOf())
                .discussionToResolve(from.discussionToResolve())
                .assigneeIds(from.assigneeIds())
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId())
                .healthStatus(from.healthStatus())
                .weight(from.weight())
                .epicId(from.epicId())
                .iterationId(from.iterationId())
                .iterationWildcardId(from.iterationWildcardId())
                .iterationCadenceId(from.iterationCadenceId())
                .statusId(from.statusId());
    }

    public GitLabCreateIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateIssueInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateIssueInputBuilder dueDate(final LocalDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabCreateIssueInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabCreateIssueInputBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabCreateIssueInputBuilder type(final GitLabIssueType type) {
        this.type = type;
        return this;
    }

    public GitLabCreateIssueInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateIssueInputBuilder iid(final Integer iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCreateIssueInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCreateIssueInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabCreateIssueInputBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabCreateIssueInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabCreateIssueInputBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCreateIssueInputBuilder mergeRequestToResolveDiscussionsOf(final String mergeRequestToResolveDiscussionsOf) {
        this.mergeRequestToResolveDiscussionsOf = mergeRequestToResolveDiscussionsOf;
        return this;
    }

    public GitLabCreateIssueInputBuilder discussionToResolve(final String discussionToResolve) {
        this.discussionToResolve = discussionToResolve;
        return this;
    }

    public GitLabCreateIssueInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitLabCreateIssueInputBuilder moveBeforeId(final String moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabCreateIssueInputBuilder moveAfterId(final String moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabCreateIssueInputBuilder healthStatus(final GitLabHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabCreateIssueInputBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabCreateIssueInputBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabCreateIssueInputBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabCreateIssueInputBuilder iterationWildcardId(final GitLabIssueCreationIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabCreateIssueInputBuilder iterationCadenceId(final String iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabCreateIssueInputBuilder statusId(final String statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabCreateIssueInput build() {
        return new GitLabCreateIssueInput(clientMutationId, description, dueDate, confidential, locked, type, projectPath, iid, title, milestoneId, labels, labelIds, createdAt, mergeRequestToResolveDiscussionsOf, discussionToResolve, assigneeIds, moveBeforeId, moveAfterId, healthStatus, weight, epicId, iterationId, iterationWildcardId, iterationCadenceId, statusId);
    }
}
