package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAdminSidekiqQueuesDeleteJobsInput(
        @Nullable String clientMutationId,
        @Nullable String organizationId,
        @Nullable String user,
        @Nullable String userId,
        @Nullable String glUserId,
        @Nullable String scopedUser,
        @Nullable String scopedUserId,
        @Nullable String project,
        @Nullable String rootNamespace,
        @Nullable String glRootNamespaceId,
        @Nullable String clientId,
        @Nullable String callerId,
        @Nullable String remoteIp,
        @Nullable String jobId,
        @Nullable String pipelineId,
        @Nullable String relatedClass,
        @Nullable String featureCategory,
        @Nullable String artifactSize,
        @Nullable String artifactUsedCdn,
        @Nullable String artifactsDependenciesSize,
        @Nullable String artifactsDependenciesCount,
        @Nullable String rootCallerId,
        @Nullable String mergeActionStatus,
        @Nullable String bulkImportEntityId,
        @Nullable String sidekiqDestinationShardRedis,
        @Nullable String kubernetesAgentId,
        @Nullable String mvccManifest,
        @Nullable String clientType,
        @Nullable String clientName,
        @Nullable String clientVersion,
        @Nullable String subscriptionPlan,
        @Nullable String aiResource,
        @Nullable String workerClass,
        String queueName) {
    public GitLabAdminSidekiqQueuesDeleteJobsInput {
        requireNonNull(queueName, "queueName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("user", user)
                .value("userId", userId)
                .value("glUserId", glUserId)
                .value("scopedUser", scopedUser)
                .value("scopedUserId", scopedUserId)
                .value("project", project)
                .value("rootNamespace", rootNamespace)
                .value("glRootNamespaceId", glRootNamespaceId)
                .value("clientId", clientId)
                .value("callerId", callerId)
                .value("remoteIp", remoteIp)
                .value("jobId", jobId)
                .value("pipelineId", pipelineId)
                .value("relatedClass", relatedClass)
                .value("featureCategory", featureCategory)
                .value("artifactSize", artifactSize)
                .value("artifactUsedCdn", artifactUsedCdn)
                .value("artifactsDependenciesSize", artifactsDependenciesSize)
                .value("artifactsDependenciesCount", artifactsDependenciesCount)
                .value("rootCallerId", rootCallerId)
                .value("mergeActionStatus", mergeActionStatus)
                .value("bulkImportEntityId", bulkImportEntityId)
                .value("sidekiqDestinationShardRedis", sidekiqDestinationShardRedis)
                .value("kubernetesAgentId", kubernetesAgentId)
                .value("mvccManifest", mvccManifest)
                .value("clientType", clientType)
                .value("clientName", clientName)
                .value("clientVersion", clientVersion)
                .value("subscriptionPlan", subscriptionPlan)
                .value("aiResource", aiResource)
                .value("workerClass", workerClass)
                .value("queueName", queueName)
                .build();
    }
}
