package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDastProfileCreateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private GitLabDastProfileScheduleInput dastProfileSchedule;
    private String name;
    private String description;
    private String branchName;
    private String dastSiteProfileId;
    private String dastScannerProfileId;
    private Boolean runAfterCreate;
    private List<String> tagList;

    private GitLabDastProfileCreateInputBuilder() {}

    public static GitLabDastProfileCreateInputBuilder builder() {
        return new GitLabDastProfileCreateInputBuilder();
    }

    public static GitLabDastProfileCreateInputBuilder builder(final GitLabDastProfileCreateInput from) {
        return new GitLabDastProfileCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .dastProfileSchedule(from.dastProfileSchedule())
                .name(from.name())
                .description(from.description())
                .branchName(from.branchName())
                .dastSiteProfileId(from.dastSiteProfileId())
                .dastScannerProfileId(from.dastScannerProfileId())
                .runAfterCreate(from.runAfterCreate())
                .tagList(from.tagList());
    }

    public GitLabDastProfileCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder dastProfileSchedule(final GitLabDastProfileScheduleInput dastProfileSchedule) {
        this.dastProfileSchedule = dastProfileSchedule;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder branchName(final String branchName) {
        this.branchName = branchName;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder dastSiteProfileId(final String dastSiteProfileId) {
        this.dastSiteProfileId = dastSiteProfileId;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder dastScannerProfileId(final String dastScannerProfileId) {
        this.dastScannerProfileId = dastScannerProfileId;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder runAfterCreate(final Boolean runAfterCreate) {
        this.runAfterCreate = runAfterCreate;
        return this;
    }

    public GitLabDastProfileCreateInputBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabDastProfileCreateInput build() {
        return new GitLabDastProfileCreateInput(clientMutationId, fullPath, dastProfileSchedule, name, description, branchName, dastSiteProfileId, dastScannerProfileId, runAfterCreate, tagList);
    }
}
