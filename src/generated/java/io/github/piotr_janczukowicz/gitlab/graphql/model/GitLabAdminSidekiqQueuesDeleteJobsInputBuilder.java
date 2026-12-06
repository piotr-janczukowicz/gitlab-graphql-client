package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdminSidekiqQueuesDeleteJobsInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String user;
    private String userId;
    private String glUserId;
    private String scopedUser;
    private String scopedUserId;
    private String project;
    private String rootNamespace;
    private String glRootNamespaceId;
    private String clientId;
    private String callerId;
    private String remoteIp;
    private String jobId;
    private String pipelineId;
    private String relatedClass;
    private String featureCategory;
    private String artifactSize;
    private String artifactUsedCdn;
    private String artifactsDependenciesSize;
    private String artifactsDependenciesCount;
    private String rootCallerId;
    private String mergeActionStatus;
    private String bulkImportEntityId;
    private String sidekiqDestinationShardRedis;
    private String kubernetesAgentId;
    private String mvccManifest;
    private String clientType;
    private String clientName;
    private String clientVersion;
    private String subscriptionPlan;
    private String aiResource;
    private String workerClass;
    private String queueName;

    private GitLabAdminSidekiqQueuesDeleteJobsInputBuilder() {}

    public static GitLabAdminSidekiqQueuesDeleteJobsInputBuilder builder() {
        return new GitLabAdminSidekiqQueuesDeleteJobsInputBuilder();
    }

    public static GitLabAdminSidekiqQueuesDeleteJobsInputBuilder builder(final GitLabAdminSidekiqQueuesDeleteJobsInput from) {
        return new GitLabAdminSidekiqQueuesDeleteJobsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .user(from.user())
                .userId(from.userId())
                .glUserId(from.glUserId())
                .scopedUser(from.scopedUser())
                .scopedUserId(from.scopedUserId())
                .project(from.project())
                .rootNamespace(from.rootNamespace())
                .glRootNamespaceId(from.glRootNamespaceId())
                .clientId(from.clientId())
                .callerId(from.callerId())
                .remoteIp(from.remoteIp())
                .jobId(from.jobId())
                .pipelineId(from.pipelineId())
                .relatedClass(from.relatedClass())
                .featureCategory(from.featureCategory())
                .artifactSize(from.artifactSize())
                .artifactUsedCdn(from.artifactUsedCdn())
                .artifactsDependenciesSize(from.artifactsDependenciesSize())
                .artifactsDependenciesCount(from.artifactsDependenciesCount())
                .rootCallerId(from.rootCallerId())
                .mergeActionStatus(from.mergeActionStatus())
                .bulkImportEntityId(from.bulkImportEntityId())
                .sidekiqDestinationShardRedis(from.sidekiqDestinationShardRedis())
                .kubernetesAgentId(from.kubernetesAgentId())
                .mvccManifest(from.mvccManifest())
                .clientType(from.clientType())
                .clientName(from.clientName())
                .clientVersion(from.clientVersion())
                .subscriptionPlan(from.subscriptionPlan())
                .aiResource(from.aiResource())
                .workerClass(from.workerClass())
                .queueName(from.queueName());
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder glUserId(final String glUserId) {
        this.glUserId = glUserId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder scopedUser(final String scopedUser) {
        this.scopedUser = scopedUser;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder scopedUserId(final String scopedUserId) {
        this.scopedUserId = scopedUserId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder rootNamespace(final String rootNamespace) {
        this.rootNamespace = rootNamespace;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder glRootNamespaceId(final String glRootNamespaceId) {
        this.glRootNamespaceId = glRootNamespaceId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder callerId(final String callerId) {
        this.callerId = callerId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder remoteIp(final String remoteIp) {
        this.remoteIp = remoteIp;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder jobId(final String jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder pipelineId(final String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder relatedClass(final String relatedClass) {
        this.relatedClass = relatedClass;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder featureCategory(final String featureCategory) {
        this.featureCategory = featureCategory;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder artifactSize(final String artifactSize) {
        this.artifactSize = artifactSize;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder artifactUsedCdn(final String artifactUsedCdn) {
        this.artifactUsedCdn = artifactUsedCdn;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder artifactsDependenciesSize(final String artifactsDependenciesSize) {
        this.artifactsDependenciesSize = artifactsDependenciesSize;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder artifactsDependenciesCount(final String artifactsDependenciesCount) {
        this.artifactsDependenciesCount = artifactsDependenciesCount;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder rootCallerId(final String rootCallerId) {
        this.rootCallerId = rootCallerId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder mergeActionStatus(final String mergeActionStatus) {
        this.mergeActionStatus = mergeActionStatus;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder bulkImportEntityId(final String bulkImportEntityId) {
        this.bulkImportEntityId = bulkImportEntityId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder sidekiqDestinationShardRedis(final String sidekiqDestinationShardRedis) {
        this.sidekiqDestinationShardRedis = sidekiqDestinationShardRedis;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder kubernetesAgentId(final String kubernetesAgentId) {
        this.kubernetesAgentId = kubernetesAgentId;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder mvccManifest(final String mvccManifest) {
        this.mvccManifest = mvccManifest;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder clientType(final String clientType) {
        this.clientType = clientType;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder clientName(final String clientName) {
        this.clientName = clientName;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder clientVersion(final String clientVersion) {
        this.clientVersion = clientVersion;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder subscriptionPlan(final String subscriptionPlan) {
        this.subscriptionPlan = subscriptionPlan;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder aiResource(final String aiResource) {
        this.aiResource = aiResource;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder workerClass(final String workerClass) {
        this.workerClass = workerClass;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInputBuilder queueName(final String queueName) {
        this.queueName = queueName;
        return this;
    }

    public GitLabAdminSidekiqQueuesDeleteJobsInput build() {
        return new GitLabAdminSidekiqQueuesDeleteJobsInput(clientMutationId, organizationId, user, userId, glUserId, scopedUser, scopedUserId, project, rootNamespace, glRootNamespaceId, clientId, callerId, remoteIp, jobId, pipelineId, relatedClass, featureCategory, artifactSize, artifactUsedCdn, artifactsDependenciesSize, artifactsDependenciesCount, rootCallerId, mergeActionStatus, bulkImportEntityId, sidekiqDestinationShardRedis, kubernetesAgentId, mvccManifest, clientType, clientName, clientVersion, subscriptionPlan, aiResource, workerClass, queueName);
    }
}
