package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateValueStreamStageInputBuilder {

    private String name;
    private Boolean custom;
    private GitLabValueStreamStageEvent endEventIdentifier;
    private String endEventLabelId;
    private Boolean hidden;
    private GitLabValueStreamStageEvent startEventIdentifier;
    private String startEventLabelId;

    private GitLabCreateValueStreamStageInputBuilder() {}

    public static GitLabCreateValueStreamStageInputBuilder builder() {
        return new GitLabCreateValueStreamStageInputBuilder();
    }

    public static GitLabCreateValueStreamStageInputBuilder builder(final GitLabCreateValueStreamStageInput from) {
        return new GitLabCreateValueStreamStageInputBuilder()
                .name(from.name())
                .custom(from.custom())
                .endEventIdentifier(from.endEventIdentifier())
                .endEventLabelId(from.endEventLabelId())
                .hidden(from.hidden())
                .startEventIdentifier(from.startEventIdentifier())
                .startEventLabelId(from.startEventLabelId());
    }

    public GitLabCreateValueStreamStageInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCreateValueStreamStageInputBuilder custom(final Boolean custom) {
        this.custom = custom;
        return this;
    }

    public GitLabCreateValueStreamStageInputBuilder endEventIdentifier(final GitLabValueStreamStageEvent endEventIdentifier) {
        this.endEventIdentifier = endEventIdentifier;
        return this;
    }

    public GitLabCreateValueStreamStageInputBuilder endEventLabelId(final String endEventLabelId) {
        this.endEventLabelId = endEventLabelId;
        return this;
    }

    public GitLabCreateValueStreamStageInputBuilder hidden(final Boolean hidden) {
        this.hidden = hidden;
        return this;
    }

    public GitLabCreateValueStreamStageInputBuilder startEventIdentifier(final GitLabValueStreamStageEvent startEventIdentifier) {
        this.startEventIdentifier = startEventIdentifier;
        return this;
    }

    public GitLabCreateValueStreamStageInputBuilder startEventLabelId(final String startEventLabelId) {
        this.startEventLabelId = startEventLabelId;
        return this;
    }

    public GitLabCreateValueStreamStageInput build() {
        return new GitLabCreateValueStreamStageInput(name, custom, endEventIdentifier, endEventLabelId, hidden, startEventIdentifier, startEventLabelId);
    }
}
