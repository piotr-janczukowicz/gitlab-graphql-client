package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDesignManagementDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> filenames;

    private GitLabDesignManagementDeleteInputBuilder() {}

    public static GitLabDesignManagementDeleteInputBuilder builder() {
        return new GitLabDesignManagementDeleteInputBuilder();
    }

    public static GitLabDesignManagementDeleteInputBuilder builder(final GitLabDesignManagementDeleteInput from) {
        return new GitLabDesignManagementDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .filenames(from.filenames());
    }

    public GitLabDesignManagementDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDesignManagementDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabDesignManagementDeleteInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabDesignManagementDeleteInputBuilder filenames(final List<String> filenames) {
        this.filenames = filenames;
        return this;
    }

    public GitLabDesignManagementDeleteInput build() {
        return new GitLabDesignManagementDeleteInput(clientMutationId, projectPath, iid, filenames);
    }
}
