package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabDuoSettingsUpdateInputBuilder {

    private String clientMutationId;
    private String aiGatewayUrl;
    private Integer aiGatewayTimeoutSeconds;
    private String duoAgentPlatformServiceUrl;
    private Boolean selfHostedDuoAgentPlatformServiceSecure;
    private Boolean duoCoreFeaturesEnabled;
    private Boolean duoCliEnabled;
    private Boolean duoProjectMemoryEnabled;
    private Boolean includeRecommendedAllowed;
    private Boolean allowAllUnixSockets;
    private Boolean allowProjectExtension;
    private Boolean requireSandbox;
    private Boolean autoModelRoutingEnabled;
    private Boolean webSearchEnabled;
    private GitLabAccessLevelEnum minimumAccessLevelExecute;
    private GitLabAccessLevelEnum minimumAccessLevelExecuteAsync;
    private GitLabAccessLevelEnum minimumAccessLevelManage;
    private GitLabAccessLevelEnum minimumAccessLevelEnableOnProjects;
    private OptionalNull<String> claudeOauthApplicationId;

    private GitLabDuoSettingsUpdateInputBuilder() {}

    public static GitLabDuoSettingsUpdateInputBuilder builder() {
        return new GitLabDuoSettingsUpdateInputBuilder();
    }

    public static GitLabDuoSettingsUpdateInputBuilder builder(final GitLabDuoSettingsUpdateInput from) {
        return new GitLabDuoSettingsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .aiGatewayUrl(from.aiGatewayUrl())
                .aiGatewayTimeoutSeconds(from.aiGatewayTimeoutSeconds())
                .duoAgentPlatformServiceUrl(from.duoAgentPlatformServiceUrl())
                .selfHostedDuoAgentPlatformServiceSecure(from.selfHostedDuoAgentPlatformServiceSecure())
                .duoCoreFeaturesEnabled(from.duoCoreFeaturesEnabled())
                .duoCliEnabled(from.duoCliEnabled())
                .duoProjectMemoryEnabled(from.duoProjectMemoryEnabled())
                .includeRecommendedAllowed(from.includeRecommendedAllowed())
                .allowAllUnixSockets(from.allowAllUnixSockets())
                .allowProjectExtension(from.allowProjectExtension())
                .requireSandbox(from.requireSandbox())
                .autoModelRoutingEnabled(from.autoModelRoutingEnabled())
                .webSearchEnabled(from.webSearchEnabled())
                .minimumAccessLevelExecute(from.minimumAccessLevelExecute())
                .minimumAccessLevelExecuteAsync(from.minimumAccessLevelExecuteAsync())
                .minimumAccessLevelManage(from.minimumAccessLevelManage())
                .minimumAccessLevelEnableOnProjects(from.minimumAccessLevelEnableOnProjects())
                .claudeOauthApplicationId(from.claudeOauthApplicationId());
    }

    public GitLabDuoSettingsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder aiGatewayUrl(final String aiGatewayUrl) {
        this.aiGatewayUrl = aiGatewayUrl;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder aiGatewayTimeoutSeconds(final Integer aiGatewayTimeoutSeconds) {
        this.aiGatewayTimeoutSeconds = aiGatewayTimeoutSeconds;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder duoAgentPlatformServiceUrl(final String duoAgentPlatformServiceUrl) {
        this.duoAgentPlatformServiceUrl = duoAgentPlatformServiceUrl;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder selfHostedDuoAgentPlatformServiceSecure(final Boolean selfHostedDuoAgentPlatformServiceSecure) {
        this.selfHostedDuoAgentPlatformServiceSecure = selfHostedDuoAgentPlatformServiceSecure;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder duoCoreFeaturesEnabled(final Boolean duoCoreFeaturesEnabled) {
        this.duoCoreFeaturesEnabled = duoCoreFeaturesEnabled;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder duoCliEnabled(final Boolean duoCliEnabled) {
        this.duoCliEnabled = duoCliEnabled;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder duoProjectMemoryEnabled(final Boolean duoProjectMemoryEnabled) {
        this.duoProjectMemoryEnabled = duoProjectMemoryEnabled;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder includeRecommendedAllowed(final Boolean includeRecommendedAllowed) {
        this.includeRecommendedAllowed = includeRecommendedAllowed;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder allowAllUnixSockets(final Boolean allowAllUnixSockets) {
        this.allowAllUnixSockets = allowAllUnixSockets;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder allowProjectExtension(final Boolean allowProjectExtension) {
        this.allowProjectExtension = allowProjectExtension;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder requireSandbox(final Boolean requireSandbox) {
        this.requireSandbox = requireSandbox;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder autoModelRoutingEnabled(final Boolean autoModelRoutingEnabled) {
        this.autoModelRoutingEnabled = autoModelRoutingEnabled;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder webSearchEnabled(final Boolean webSearchEnabled) {
        this.webSearchEnabled = webSearchEnabled;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder minimumAccessLevelExecute(final GitLabAccessLevelEnum minimumAccessLevelExecute) {
        this.minimumAccessLevelExecute = minimumAccessLevelExecute;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder minimumAccessLevelExecuteAsync(final GitLabAccessLevelEnum minimumAccessLevelExecuteAsync) {
        this.minimumAccessLevelExecuteAsync = minimumAccessLevelExecuteAsync;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder minimumAccessLevelManage(final GitLabAccessLevelEnum minimumAccessLevelManage) {
        this.minimumAccessLevelManage = minimumAccessLevelManage;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder minimumAccessLevelEnableOnProjects(final GitLabAccessLevelEnum minimumAccessLevelEnableOnProjects) {
        this.minimumAccessLevelEnableOnProjects = minimumAccessLevelEnableOnProjects;
        return this;
    }

    public GitLabDuoSettingsUpdateInputBuilder claudeOauthApplicationId(final OptionalNull<String> claudeOauthApplicationId) {
        this.claudeOauthApplicationId = claudeOauthApplicationId;
        return this;
    }

    public GitLabDuoSettingsUpdateInput build() {
        return new GitLabDuoSettingsUpdateInput(clientMutationId, aiGatewayUrl, aiGatewayTimeoutSeconds, duoAgentPlatformServiceUrl, selfHostedDuoAgentPlatformServiceSecure, duoCoreFeaturesEnabled, duoCliEnabled, duoProjectMemoryEnabled, includeRecommendedAllowed, allowAllUnixSockets, allowProjectExtension, requireSandbox, autoModelRoutingEnabled, webSearchEnabled, minimumAccessLevelExecute, minimumAccessLevelExecuteAsync, minimumAccessLevelManage, minimumAccessLevelEnableOnProjects, claudeOauthApplicationId);
    }
}
