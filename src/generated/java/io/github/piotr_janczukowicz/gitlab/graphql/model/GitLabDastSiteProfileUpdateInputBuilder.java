package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDastSiteProfileUpdateInputBuilder {

    private String clientMutationId;
    private String profileName;
    private String targetUrl;
    private GitLabDastTargetTypeEnum targetType;
    private GitLabDastScanMethodType scanMethod;
    private String scanFilePath;
    private String requestHeaders;
    private GitLabDastSiteProfileAuthInput auth;
    private String fullPath;
    private String id;
    private List<String> excludedUrls;
    private List<GitLabJson> optionalVariables;

    private GitLabDastSiteProfileUpdateInputBuilder() {}

    public static GitLabDastSiteProfileUpdateInputBuilder builder() {
        return new GitLabDastSiteProfileUpdateInputBuilder();
    }

    public static GitLabDastSiteProfileUpdateInputBuilder builder(final GitLabDastSiteProfileUpdateInput from) {
        return new GitLabDastSiteProfileUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .profileName(from.profileName())
                .targetUrl(from.targetUrl())
                .targetType(from.targetType())
                .scanMethod(from.scanMethod())
                .scanFilePath(from.scanFilePath())
                .requestHeaders(from.requestHeaders())
                .auth(from.auth())
                .fullPath(from.fullPath())
                .id(from.id())
                .excludedUrls(from.excludedUrls())
                .optionalVariables(from.optionalVariables());
    }

    public GitLabDastSiteProfileUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder profileName(final String profileName) {
        this.profileName = profileName;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder targetType(final GitLabDastTargetTypeEnum targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder scanMethod(final GitLabDastScanMethodType scanMethod) {
        this.scanMethod = scanMethod;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder scanFilePath(final String scanFilePath) {
        this.scanFilePath = scanFilePath;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder requestHeaders(final String requestHeaders) {
        this.requestHeaders = requestHeaders;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder auth(final GitLabDastSiteProfileAuthInput auth) {
        this.auth = auth;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder excludedUrls(final List<String> excludedUrls) {
        this.excludedUrls = excludedUrls;
        return this;
    }

    public GitLabDastSiteProfileUpdateInputBuilder optionalVariables(final List<GitLabJson> optionalVariables) {
        this.optionalVariables = optionalVariables;
        return this;
    }

    public GitLabDastSiteProfileUpdateInput build() {
        return new GitLabDastSiteProfileUpdateInput(clientMutationId, profileName, targetUrl, targetType, scanMethod, scanFilePath, requestHeaders, auth, fullPath, id, excludedUrls, optionalVariables);
    }
}
