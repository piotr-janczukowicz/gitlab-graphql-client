package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDastScannerProfileUpdateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String id;
    private String profileName;
    private Integer spiderTimeout;
    private Integer targetTimeout;
    private GitLabDastScanTypeEnum scanType;
    private Boolean useAjaxSpider;
    private Boolean showDebugMessages;
    private List<String> tagList;

    private GitLabDastScannerProfileUpdateInputBuilder() {}

    public static GitLabDastScannerProfileUpdateInputBuilder builder() {
        return new GitLabDastScannerProfileUpdateInputBuilder();
    }

    public static GitLabDastScannerProfileUpdateInputBuilder builder(final GitLabDastScannerProfileUpdateInput from) {
        return new GitLabDastScannerProfileUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .id(from.id())
                .profileName(from.profileName())
                .spiderTimeout(from.spiderTimeout())
                .targetTimeout(from.targetTimeout())
                .scanType(from.scanType())
                .useAjaxSpider(from.useAjaxSpider())
                .showDebugMessages(from.showDebugMessages())
                .tagList(from.tagList());
    }

    public GitLabDastScannerProfileUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder profileName(final String profileName) {
        this.profileName = profileName;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder spiderTimeout(final Integer spiderTimeout) {
        this.spiderTimeout = spiderTimeout;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder targetTimeout(final Integer targetTimeout) {
        this.targetTimeout = targetTimeout;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder scanType(final GitLabDastScanTypeEnum scanType) {
        this.scanType = scanType;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder useAjaxSpider(final Boolean useAjaxSpider) {
        this.useAjaxSpider = useAjaxSpider;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder showDebugMessages(final Boolean showDebugMessages) {
        this.showDebugMessages = showDebugMessages;
        return this;
    }

    public GitLabDastScannerProfileUpdateInputBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabDastScannerProfileUpdateInput build() {
        return new GitLabDastScannerProfileUpdateInput(clientMutationId, fullPath, id, profileName, spiderTimeout, targetTimeout, scanType, useAjaxSpider, showDebugMessages, tagList);
    }
}
