package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;
import java.util.List;

@Generated
public final class GitLabDesignManagementUploadInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<Upload> files;

    private GitLabDesignManagementUploadInputBuilder() {}

    public static GitLabDesignManagementUploadInputBuilder builder() {
        return new GitLabDesignManagementUploadInputBuilder();
    }

    public static GitLabDesignManagementUploadInputBuilder builder(final GitLabDesignManagementUploadInput from) {
        return new GitLabDesignManagementUploadInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .files(from.files());
    }

    public GitLabDesignManagementUploadInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDesignManagementUploadInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabDesignManagementUploadInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabDesignManagementUploadInputBuilder files(final List<Upload> files) {
        this.files = files;
        return this;
    }

    public GitLabDesignManagementUploadInput build() {
        return new GitLabDesignManagementUploadInput(clientMutationId, projectPath, iid, files);
    }
}
