package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAscpSecurityContextCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String componentId;
    private String scanId;
    private String summary;
    private String authenticationModel;
    private String authorizationModel;
    private String dataSensitivity;
    private List<GitLabAscpSecurityBoundary> securityBoundary;
    private List<GitLabAscpSecurityGuidelineInput> guidelines;

    private GitLabAscpSecurityContextCreateInputBuilder() {}

    public static GitLabAscpSecurityContextCreateInputBuilder builder() {
        return new GitLabAscpSecurityContextCreateInputBuilder();
    }

    public static GitLabAscpSecurityContextCreateInputBuilder builder(final GitLabAscpSecurityContextCreateInput from) {
        return new GitLabAscpSecurityContextCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .componentId(from.componentId())
                .scanId(from.scanId())
                .summary(from.summary())
                .authenticationModel(from.authenticationModel())
                .authorizationModel(from.authorizationModel())
                .dataSensitivity(from.dataSensitivity())
                .securityBoundary(from.securityBoundary())
                .guidelines(from.guidelines());
    }

    public GitLabAscpSecurityContextCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder componentId(final String componentId) {
        this.componentId = componentId;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder scanId(final String scanId) {
        this.scanId = scanId;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder authenticationModel(final String authenticationModel) {
        this.authenticationModel = authenticationModel;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder authorizationModel(final String authorizationModel) {
        this.authorizationModel = authorizationModel;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder dataSensitivity(final String dataSensitivity) {
        this.dataSensitivity = dataSensitivity;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder securityBoundary(final List<GitLabAscpSecurityBoundary> securityBoundary) {
        this.securityBoundary = securityBoundary;
        return this;
    }

    public GitLabAscpSecurityContextCreateInputBuilder guidelines(final List<GitLabAscpSecurityGuidelineInput> guidelines) {
        this.guidelines = guidelines;
        return this;
    }

    public GitLabAscpSecurityContextCreateInput build() {
        return new GitLabAscpSecurityContextCreateInput(clientMutationId, projectPath, componentId, scanId, summary, authenticationModel, authorizationModel, dataSensitivity, securityBoundary, guidelines);
    }
}
