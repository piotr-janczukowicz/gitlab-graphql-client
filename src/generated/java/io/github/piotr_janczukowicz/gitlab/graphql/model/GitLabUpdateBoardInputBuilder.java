package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUpdateBoardInputBuilder {

    private String clientMutationId;
    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private String id;
    private String assigneeId;
    private String milestoneId;
    private String iterationId;
    private String iterationCadenceId;
    private Integer weight;
    private List<String> labels;
    private List<String> labelIds;

    private GitLabUpdateBoardInputBuilder() {}

    public static GitLabUpdateBoardInputBuilder builder() {
        return new GitLabUpdateBoardInputBuilder();
    }

    public static GitLabUpdateBoardInputBuilder builder(final GitLabUpdateBoardInput from) {
        return new GitLabUpdateBoardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .id(from.id())
                .assigneeId(from.assigneeId())
                .milestoneId(from.milestoneId())
                .iterationId(from.iterationId())
                .iterationCadenceId(from.iterationCadenceId())
                .weight(from.weight())
                .labels(from.labels())
                .labelIds(from.labelIds());
    }

    public GitLabUpdateBoardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateBoardInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUpdateBoardInputBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabUpdateBoardInputBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabUpdateBoardInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateBoardInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabUpdateBoardInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabUpdateBoardInputBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabUpdateBoardInputBuilder iterationCadenceId(final String iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabUpdateBoardInputBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabUpdateBoardInputBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabUpdateBoardInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitLabUpdateBoardInput build() {
        return new GitLabUpdateBoardInput(clientMutationId, name, hideBacklogList, hideClosedList, id, assigneeId, milestoneId, iterationId, iterationCadenceId, weight, labels, labelIds);
    }
}
