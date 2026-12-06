package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabValueStreamCreateInputBuilder {

    private String clientMutationId;
    private GitLabValueStreamSettingInput setting;
    private String name;
    private List<GitLabCreateValueStreamStageInput> stages;
    private String namespacePath;

    private GitLabValueStreamCreateInputBuilder() {}

    public static GitLabValueStreamCreateInputBuilder builder() {
        return new GitLabValueStreamCreateInputBuilder();
    }

    public static GitLabValueStreamCreateInputBuilder builder(final GitLabValueStreamCreateInput from) {
        return new GitLabValueStreamCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .setting(from.setting())
                .name(from.name())
                .stages(from.stages())
                .namespacePath(from.namespacePath());
    }

    public GitLabValueStreamCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabValueStreamCreateInputBuilder setting(final GitLabValueStreamSettingInput setting) {
        this.setting = setting;
        return this;
    }

    public GitLabValueStreamCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabValueStreamCreateInputBuilder stages(final List<GitLabCreateValueStreamStageInput> stages) {
        this.stages = stages;
        return this;
    }

    public GitLabValueStreamCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabValueStreamCreateInput build() {
        return new GitLabValueStreamCreateInput(clientMutationId, setting, name, stages, namespacePath);
    }
}
