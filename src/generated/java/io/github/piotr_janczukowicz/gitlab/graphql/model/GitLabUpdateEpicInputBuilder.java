package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUpdateEpicInputBuilder {

    private String clientMutationId;
    private String iid;
    private String groupPath;
    private String title;
    private String description;
    private Boolean confidential;
    private String startDateFixed;
    private String dueDateFixed;
    private Boolean startDateIsFixed;
    private Boolean dueDateIsFixed;
    private List<String> addLabelIds;
    private List<String> removeLabelIds;
    private List<String> addLabels;
    private String color;
    private GitLabEpicStateEvent stateEvent;
    private List<String> removeLabels;

    private GitLabUpdateEpicInputBuilder() {}

    public static GitLabUpdateEpicInputBuilder builder() {
        return new GitLabUpdateEpicInputBuilder();
    }

    public static GitLabUpdateEpicInputBuilder builder(final GitLabUpdateEpicInput from) {
        return new GitLabUpdateEpicInputBuilder()
                .clientMutationId(from.clientMutationId())
                .iid(from.iid())
                .groupPath(from.groupPath())
                .title(from.title())
                .description(from.description())
                .confidential(from.confidential())
                .startDateFixed(from.startDateFixed())
                .dueDateFixed(from.dueDateFixed())
                .startDateIsFixed(from.startDateIsFixed())
                .dueDateIsFixed(from.dueDateIsFixed())
                .addLabelIds(from.addLabelIds())
                .removeLabelIds(from.removeLabelIds())
                .addLabels(from.addLabels())
                .color(from.color())
                .stateEvent(from.stateEvent())
                .removeLabels(from.removeLabels());
    }

    public GitLabUpdateEpicInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateEpicInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabUpdateEpicInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabUpdateEpicInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabUpdateEpicInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUpdateEpicInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabUpdateEpicInputBuilder startDateFixed(final String startDateFixed) {
        this.startDateFixed = startDateFixed;
        return this;
    }

    public GitLabUpdateEpicInputBuilder dueDateFixed(final String dueDateFixed) {
        this.dueDateFixed = dueDateFixed;
        return this;
    }

    public GitLabUpdateEpicInputBuilder startDateIsFixed(final Boolean startDateIsFixed) {
        this.startDateIsFixed = startDateIsFixed;
        return this;
    }

    public GitLabUpdateEpicInputBuilder dueDateIsFixed(final Boolean dueDateIsFixed) {
        this.dueDateIsFixed = dueDateIsFixed;
        return this;
    }

    public GitLabUpdateEpicInputBuilder addLabelIds(final List<String> addLabelIds) {
        this.addLabelIds = addLabelIds;
        return this;
    }

    public GitLabUpdateEpicInputBuilder removeLabelIds(final List<String> removeLabelIds) {
        this.removeLabelIds = removeLabelIds;
        return this;
    }

    public GitLabUpdateEpicInputBuilder addLabels(final List<String> addLabels) {
        this.addLabels = addLabels;
        return this;
    }

    public GitLabUpdateEpicInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabUpdateEpicInputBuilder stateEvent(final GitLabEpicStateEvent stateEvent) {
        this.stateEvent = stateEvent;
        return this;
    }

    public GitLabUpdateEpicInputBuilder removeLabels(final List<String> removeLabels) {
        this.removeLabels = removeLabels;
        return this;
    }

    public GitLabUpdateEpicInput build() {
        return new GitLabUpdateEpicInput(clientMutationId, iid, groupPath, title, description, confidential, startDateFixed, dueDateFixed, startDateIsFixed, dueDateIsFixed, addLabelIds, removeLabelIds, addLabels, color, stateEvent, removeLabels);
    }
}
