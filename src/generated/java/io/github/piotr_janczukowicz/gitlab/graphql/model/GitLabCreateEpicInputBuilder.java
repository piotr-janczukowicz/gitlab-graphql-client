package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCreateEpicInputBuilder {

    private String clientMutationId;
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

    private GitLabCreateEpicInputBuilder() {}

    public static GitLabCreateEpicInputBuilder builder() {
        return new GitLabCreateEpicInputBuilder();
    }

    public static GitLabCreateEpicInputBuilder builder(final GitLabCreateEpicInput from) {
        return new GitLabCreateEpicInputBuilder()
                .clientMutationId(from.clientMutationId())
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
                .color(from.color());
    }

    public GitLabCreateEpicInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateEpicInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabCreateEpicInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCreateEpicInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateEpicInputBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabCreateEpicInputBuilder startDateFixed(final String startDateFixed) {
        this.startDateFixed = startDateFixed;
        return this;
    }

    public GitLabCreateEpicInputBuilder dueDateFixed(final String dueDateFixed) {
        this.dueDateFixed = dueDateFixed;
        return this;
    }

    public GitLabCreateEpicInputBuilder startDateIsFixed(final Boolean startDateIsFixed) {
        this.startDateIsFixed = startDateIsFixed;
        return this;
    }

    public GitLabCreateEpicInputBuilder dueDateIsFixed(final Boolean dueDateIsFixed) {
        this.dueDateIsFixed = dueDateIsFixed;
        return this;
    }

    public GitLabCreateEpicInputBuilder addLabelIds(final List<String> addLabelIds) {
        this.addLabelIds = addLabelIds;
        return this;
    }

    public GitLabCreateEpicInputBuilder removeLabelIds(final List<String> removeLabelIds) {
        this.removeLabelIds = removeLabelIds;
        return this;
    }

    public GitLabCreateEpicInputBuilder addLabels(final List<String> addLabels) {
        this.addLabels = addLabels;
        return this;
    }

    public GitLabCreateEpicInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabCreateEpicInput build() {
        return new GitLabCreateEpicInput(clientMutationId, groupPath, title, description, confidential, startDateFixed, dueDateFixed, startDateIsFixed, dueDateIsFixed, addLabelIds, removeLabelIds, addLabels, color);
    }
}
