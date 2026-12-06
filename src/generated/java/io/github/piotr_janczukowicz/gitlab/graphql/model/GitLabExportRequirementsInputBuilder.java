package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabExportRequirementsInputBuilder {

    private String clientMutationId;
    private GitLabSort sort;
    private GitLabRequirementState state;
    private String search;
    private List<String> authorUsername;
    private String projectPath;
    private List<String> selectedFields;

    private GitLabExportRequirementsInputBuilder() {}

    public static GitLabExportRequirementsInputBuilder builder() {
        return new GitLabExportRequirementsInputBuilder();
    }

    public static GitLabExportRequirementsInputBuilder builder(final GitLabExportRequirementsInput from) {
        return new GitLabExportRequirementsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .sort(from.sort())
                .state(from.state())
                .search(from.search())
                .authorUsername(from.authorUsername())
                .projectPath(from.projectPath())
                .selectedFields(from.selectedFields());
    }

    public GitLabExportRequirementsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabExportRequirementsInputBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabExportRequirementsInputBuilder state(final GitLabRequirementState state) {
        this.state = state;
        return this;
    }

    public GitLabExportRequirementsInputBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabExportRequirementsInputBuilder authorUsername(final List<String> authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabExportRequirementsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabExportRequirementsInputBuilder selectedFields(final List<String> selectedFields) {
        this.selectedFields = selectedFields;
        return this;
    }

    public GitLabExportRequirementsInput build() {
        return new GitLabExportRequirementsInput(clientMutationId, sort, state, search, authorUsername, projectPath, selectedFields);
    }
}
