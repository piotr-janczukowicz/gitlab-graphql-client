package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabValueStreamUpdateInputBuilder {

    private String clientMutationId;
    private GitLabValueStreamSettingInput setting;
    private String id;
    private String name;
    private List<GitLabUpdateValueStreamStageInput> stages;

    private GitLabValueStreamUpdateInputBuilder() {}

    public static GitLabValueStreamUpdateInputBuilder builder() {
        return new GitLabValueStreamUpdateInputBuilder();
    }

    public static GitLabValueStreamUpdateInputBuilder builder(final GitLabValueStreamUpdateInput from) {
        return new GitLabValueStreamUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .setting(from.setting())
                .id(from.id())
                .name(from.name())
                .stages(from.stages());
    }

    public GitLabValueStreamUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabValueStreamUpdateInputBuilder setting(final GitLabValueStreamSettingInput setting) {
        this.setting = setting;
        return this;
    }

    public GitLabValueStreamUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabValueStreamUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabValueStreamUpdateInputBuilder stages(final List<GitLabUpdateValueStreamStageInput> stages) {
        this.stages = stages;
        return this;
    }

    public GitLabValueStreamUpdateInput build() {
        return new GitLabValueStreamUpdateInput(clientMutationId, setting, id, name, stages);
    }
}
