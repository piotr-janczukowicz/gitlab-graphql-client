package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDastProfileUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String fullPath;
    private GitLabDastProfileScheduleInput dastProfileSchedule;
    private String name;
    private String description;
    private String branchName;
    private String dastSiteProfileId;
    private String dastScannerProfileId;
    private Boolean runAfterUpdate;
    private List<String> tagList;

    private GitLabDastProfileUpdateInputBuilder() {}

    public static GitLabDastProfileUpdateInputBuilder builder() {
        return new GitLabDastProfileUpdateInputBuilder();
    }

    public static GitLabDastProfileUpdateInputBuilder builder(final GitLabDastProfileUpdateInput from) {
        return new GitLabDastProfileUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .fullPath(from.fullPath())
                .dastProfileSchedule(from.dastProfileSchedule())
                .name(from.name())
                .description(from.description())
                .branchName(from.branchName())
                .dastSiteProfileId(from.dastSiteProfileId())
                .dastScannerProfileId(from.dastScannerProfileId())
                .runAfterUpdate(from.runAfterUpdate())
                .tagList(from.tagList());
    }

    public GitLabDastProfileUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder dastProfileSchedule(final GitLabDastProfileScheduleInput dastProfileSchedule) {
        this.dastProfileSchedule = dastProfileSchedule;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder branchName(final String branchName) {
        this.branchName = branchName;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder dastSiteProfileId(final String dastSiteProfileId) {
        this.dastSiteProfileId = dastSiteProfileId;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder dastScannerProfileId(final String dastScannerProfileId) {
        this.dastScannerProfileId = dastScannerProfileId;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder runAfterUpdate(final Boolean runAfterUpdate) {
        this.runAfterUpdate = runAfterUpdate;
        return this;
    }

    public GitLabDastProfileUpdateInputBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabDastProfileUpdateInput build() {
        return new GitLabDastProfileUpdateInput(clientMutationId, id, fullPath, dastProfileSchedule, name, description, branchName, dastSiteProfileId, dastScannerProfileId, runAfterUpdate, tagList);
    }
}
