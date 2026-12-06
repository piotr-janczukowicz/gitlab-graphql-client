package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminSidekiqQueuesDeleteJobsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenQueueNameIsNull() {
        final GitLabAdminSidekiqQueuesDeleteJobsInputBuilder builder =
                GitLabAdminSidekiqQueuesDeleteJobsInputBuilder.builder(
                                ModelCatalogFixtures.adminSidekiqQueuesDeleteJobsInput())
                        .queueName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("queueName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAdminSidekiqQueuesDeleteJobsInput input = GitLabAdminSidekiqQueuesDeleteJobsInputBuilder.builder()
                .queueName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("queueName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAdminSidekiqQueuesDeleteJobsInput input = GitLabAdminSidekiqQueuesDeleteJobsInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .user("x")
                .userId("x")
                .glUserId("x")
                .scopedUser("x")
                .scopedUserId("x")
                .project("x")
                .rootNamespace("x")
                .glRootNamespaceId("x")
                .clientId("x")
                .callerId("x")
                .remoteIp("x")
                .jobId("x")
                .pipelineId("x")
                .relatedClass("x")
                .featureCategory("x")
                .artifactSize("x")
                .artifactUsedCdn("x")
                .artifactsDependenciesSize("x")
                .artifactsDependenciesCount("x")
                .rootCallerId("x")
                .mergeActionStatus("x")
                .bulkImportEntityId("x")
                .sidekiqDestinationShardRedis("x")
                .kubernetesAgentId("x")
                .mvccManifest("x")
                .clientType("x")
                .clientName("x")
                .clientVersion("x")
                .subscriptionPlan("x")
                .aiResource("x")
                .workerClass("x")
                .queueName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("user", "x"),
                        entry("userId", "x"),
                        entry("glUserId", "x"),
                        entry("scopedUser", "x"),
                        entry("scopedUserId", "x"),
                        entry("project", "x"),
                        entry("rootNamespace", "x"),
                        entry("glRootNamespaceId", "x"),
                        entry("clientId", "x"),
                        entry("callerId", "x"),
                        entry("remoteIp", "x"),
                        entry("jobId", "x"),
                        entry("pipelineId", "x"),
                        entry("relatedClass", "x"),
                        entry("featureCategory", "x"),
                        entry("artifactSize", "x"),
                        entry("artifactUsedCdn", "x"),
                        entry("artifactsDependenciesSize", "x"),
                        entry("artifactsDependenciesCount", "x"),
                        entry("rootCallerId", "x"),
                        entry("mergeActionStatus", "x"),
                        entry("bulkImportEntityId", "x"),
                        entry("sidekiqDestinationShardRedis", "x"),
                        entry("kubernetesAgentId", "x"),
                        entry("mvccManifest", "x"),
                        entry("clientType", "x"),
                        entry("clientName", "x"),
                        entry("clientVersion", "x"),
                        entry("subscriptionPlan", "x"),
                        entry("aiResource", "x"),
                        entry("workerClass", "x"),
                        entry("queueName", "x"));
    }
}
