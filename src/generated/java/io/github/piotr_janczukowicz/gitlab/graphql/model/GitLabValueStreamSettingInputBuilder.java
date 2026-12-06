package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabValueStreamSettingInputBuilder {

    private List<String> projectIdsFilter;

    private GitLabValueStreamSettingInputBuilder() {}

    public static GitLabValueStreamSettingInputBuilder builder() {
        return new GitLabValueStreamSettingInputBuilder();
    }

    public static GitLabValueStreamSettingInputBuilder builder(final GitLabValueStreamSettingInput from) {
        return new GitLabValueStreamSettingInputBuilder()
                .projectIdsFilter(from.projectIdsFilter());
    }

    public GitLabValueStreamSettingInputBuilder projectIdsFilter(final List<String> projectIdsFilter) {
        this.projectIdsFilter = projectIdsFilter;
        return this;
    }

    public GitLabValueStreamSettingInput build() {
        return new GitLabValueStreamSettingInput(projectIdsFilter);
    }
}
