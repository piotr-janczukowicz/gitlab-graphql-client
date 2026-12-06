package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCreateBoardInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String groupPath;
    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private String assigneeId;
    private String milestoneId;
    private String iterationId;
    private String iterationCadenceId;
    private Integer weight;
    private List<String> labels;
    private List<String> labelIds;

    private GitLabCreateBoardInputBuilder() {}

    public static GitLabCreateBoardInputBuilder builder() {
        return new GitLabCreateBoardInputBuilder();
    }

    public static GitLabCreateBoardInputBuilder builder(final GitLabCreateBoardInput from) {
        return new GitLabCreateBoardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .groupPath(from.groupPath())
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .assigneeId(from.assigneeId())
                .milestoneId(from.milestoneId())
                .iterationId(from.iterationId())
                .iterationCadenceId(from.iterationCadenceId())
                .weight(from.weight())
                .labels(from.labels())
                .labelIds(from.labelIds());
    }

    public GitLabCreateBoardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateBoardInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateBoardInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabCreateBoardInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCreateBoardInputBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabCreateBoardInputBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabCreateBoardInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabCreateBoardInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabCreateBoardInputBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabCreateBoardInputBuilder iterationCadenceId(final String iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabCreateBoardInputBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabCreateBoardInputBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabCreateBoardInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabCreateBoardInput build() {
        return new GitLabCreateBoardInput(clientMutationId, projectPath, groupPath, name, hideBacklogList, hideClosedList, assigneeId, milestoneId, iterationId, iterationCadenceId, weight, labels, labelIds);
    }
}
