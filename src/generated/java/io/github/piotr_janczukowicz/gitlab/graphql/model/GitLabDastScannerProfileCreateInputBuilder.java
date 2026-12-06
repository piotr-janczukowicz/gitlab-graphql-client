package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDastScannerProfileCreateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String profileName;
    private Integer spiderTimeout;
    private Integer targetTimeout;
    private GitLabDastScanTypeEnum scanType;
    private Boolean useAjaxSpider;
    private Boolean showDebugMessages;
    private List<String> tagList;

    private GitLabDastScannerProfileCreateInputBuilder() {}

    public static GitLabDastScannerProfileCreateInputBuilder builder() {
        return new GitLabDastScannerProfileCreateInputBuilder();
    }

    public static GitLabDastScannerProfileCreateInputBuilder builder(final GitLabDastScannerProfileCreateInput from) {
        return new GitLabDastScannerProfileCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .profileName(from.profileName())
                .spiderTimeout(from.spiderTimeout())
                .targetTimeout(from.targetTimeout())
                .scanType(from.scanType())
                .useAjaxSpider(from.useAjaxSpider())
                .showDebugMessages(from.showDebugMessages())
                .tagList(from.tagList());
    }

    public GitLabDastScannerProfileCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder profileName(final String profileName) {
        this.profileName = profileName;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder spiderTimeout(final Integer spiderTimeout) {
        this.spiderTimeout = spiderTimeout;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder targetTimeout(final Integer targetTimeout) {
        this.targetTimeout = targetTimeout;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder scanType(final GitLabDastScanTypeEnum scanType) {
        this.scanType = scanType;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder useAjaxSpider(final Boolean useAjaxSpider) {
        this.useAjaxSpider = useAjaxSpider;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder showDebugMessages(final Boolean showDebugMessages) {
        this.showDebugMessages = showDebugMessages;
        return this;
    }

    public GitLabDastScannerProfileCreateInputBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabDastScannerProfileCreateInput build() {
        return new GitLabDastScannerProfileCreateInput(clientMutationId, fullPath, profileName, spiderTimeout, targetTimeout, scanType, useAjaxSpider, showDebugMessages, tagList);
    }
}
