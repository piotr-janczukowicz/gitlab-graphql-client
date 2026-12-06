package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateValueStreamStageInputBuilder {

    private String name;
    private Boolean custom;
    private GitLabValueStreamStageEvent endEventIdentifier;
    private String endEventLabelId;
    private Boolean hidden;
    private GitLabValueStreamStageEvent startEventIdentifier;
    private String startEventLabelId;
    private String id;

    private GitLabUpdateValueStreamStageInputBuilder() {}

    public static GitLabUpdateValueStreamStageInputBuilder builder() {
        return new GitLabUpdateValueStreamStageInputBuilder();
    }

    public static GitLabUpdateValueStreamStageInputBuilder builder(final GitLabUpdateValueStreamStageInput from) {
        return new GitLabUpdateValueStreamStageInputBuilder()
                .name(from.name())
                .custom(from.custom())
                .endEventIdentifier(from.endEventIdentifier())
                .endEventLabelId(from.endEventLabelId())
                .hidden(from.hidden())
                .startEventIdentifier(from.startEventIdentifier())
                .startEventLabelId(from.startEventLabelId())
                .id(from.id());
    }

    public GitLabUpdateValueStreamStageInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUpdateValueStreamStageInputBuilder custom(final Boolean custom) {
        this.custom = custom;
        return this;
    }

    public GitLabUpdateValueStreamStageInputBuilder endEventIdentifier(final GitLabValueStreamStageEvent endEventIdentifier) {
        this.endEventIdentifier = endEventIdentifier;
        return this;
    }

    public GitLabUpdateValueStreamStageInputBuilder endEventLabelId(final String endEventLabelId) {
        this.endEventLabelId = endEventLabelId;
        return this;
    }

    public GitLabUpdateValueStreamStageInputBuilder hidden(final Boolean hidden) {
        this.hidden = hidden;
        return this;
    }

    public GitLabUpdateValueStreamStageInputBuilder startEventIdentifier(final GitLabValueStreamStageEvent startEventIdentifier) {
        this.startEventIdentifier = startEventIdentifier;
        return this;
    }

    public GitLabUpdateValueStreamStageInputBuilder startEventLabelId(final String startEventLabelId) {
        this.startEventLabelId = startEventLabelId;
        return this;
    }

    public GitLabUpdateValueStreamStageInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateValueStreamStageInput build() {
        return new GitLabUpdateValueStreamStageInput(name, custom, endEventIdentifier, endEventLabelId, hidden, startEventIdentifier, startEventLabelId, id);
    }
}
