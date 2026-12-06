package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDastSiteProfileCreateInputBuilder {

    private String clientMutationId;
    private String profileName;
    private String targetUrl;
    private GitLabDastTargetTypeEnum targetType;
    private GitLabDastScanMethodType scanMethod;
    private String scanFilePath;
    private String requestHeaders;
    private GitLabDastSiteProfileAuthInput auth;
    private String fullPath;
    private List<String> excludedUrls;
    private List<GitLabJson> optionalVariables;

    private GitLabDastSiteProfileCreateInputBuilder() {}

    public static GitLabDastSiteProfileCreateInputBuilder builder() {
        return new GitLabDastSiteProfileCreateInputBuilder();
    }

    public static GitLabDastSiteProfileCreateInputBuilder builder(final GitLabDastSiteProfileCreateInput from) {
        return new GitLabDastSiteProfileCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .profileName(from.profileName())
                .targetUrl(from.targetUrl())
                .targetType(from.targetType())
                .scanMethod(from.scanMethod())
                .scanFilePath(from.scanFilePath())
                .requestHeaders(from.requestHeaders())
                .auth(from.auth())
                .fullPath(from.fullPath())
                .excludedUrls(from.excludedUrls())
                .optionalVariables(from.optionalVariables());
    }

    public GitLabDastSiteProfileCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder profileName(final String profileName) {
        this.profileName = profileName;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder targetType(final GitLabDastTargetTypeEnum targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder scanMethod(final GitLabDastScanMethodType scanMethod) {
        this.scanMethod = scanMethod;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder scanFilePath(final String scanFilePath) {
        this.scanFilePath = scanFilePath;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder requestHeaders(final String requestHeaders) {
        this.requestHeaders = requestHeaders;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder auth(final GitLabDastSiteProfileAuthInput auth) {
        this.auth = auth;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder excludedUrls(final List<String> excludedUrls) {
        this.excludedUrls = excludedUrls;
        return this;
    }

    public GitLabDastSiteProfileCreateInputBuilder optionalVariables(final List<GitLabJson> optionalVariables) {
        this.optionalVariables = optionalVariables;
        return this;
    }

    public GitLabDastSiteProfileCreateInput build() {
        return new GitLabDastSiteProfileCreateInput(clientMutationId, profileName, targetUrl, targetType, scanMethod, scanFilePath, requestHeaders, auth, fullPath, excludedUrls, optionalVariables);
    }
}
