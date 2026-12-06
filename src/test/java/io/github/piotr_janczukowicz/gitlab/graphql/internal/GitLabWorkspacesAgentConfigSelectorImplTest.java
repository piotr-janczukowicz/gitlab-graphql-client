package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImagePullSecretsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKubernetesAnnotationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKubernetesLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNetworkPolicyEgressSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceQuotasSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkspacesAgentConfigSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"allowPrivilegeEscalation\":true" + ","
            + "\"annotations\":[{\"key\": \"x\"}]" + "," + "\"clusterAgent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"defaultResourcesPerWorkspaceContainer\":{\"limits\": {\"cpu\": \"x\"}}" + ","
            + "\"defaultRuntimeClass\":\"x\"" + "," + "\"dnsZone\":\"x\"" + "," + "\"enabled\":true" + ","
            + "\"gitlabWorkspacesProxyNamespace\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"imagePullSecrets\":[{\"name\": \"x\"}]" + "," + "\"labels\":[{\"key\": \"x\"}]" + ","
            + "\"maxResourcesPerWorkspace\":{\"limits\": {\"cpu\": \"x\"}}" + ","
            + "\"networkPolicyEgress\":[{\"allow\": \"x\"}]" + "," + "\"networkPolicyEnabled\":true" + ","
            + "\"projectId\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"useKubernetesUserNamespaces\":true" + "," + "\"workspacesPerUserQuota\":1" + ","
            + "\"workspacesQuota\":1" + "}";

    private static List<Object> readWithArguments(final GitLabWorkspacesAgentConfigSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowPrivilegeEscalation());
        values.add(selector.annotations(GitLabKubernetesAnnotationSelector::key));
        values.add(selector.clusterAgent(GitLabClusterAgentSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.defaultResourcesPerWorkspaceContainer(
                child -> child.limits(GitLabResourceQuotasSelector::cpu)));
        values.add(selector.defaultRuntimeClass());
        values.add(selector.dnsZone());
        values.add(selector.enabled());
        values.add(selector.gitlabWorkspacesProxyNamespace());
        values.add(selector.id());
        values.add(selector.imagePullSecrets(GitLabImagePullSecretsSelector::name));
        values.add(selector.labels(GitLabKubernetesLabelSelector::key));
        values.add(selector.maxResourcesPerWorkspace(child -> child.limits(GitLabResourceQuotasSelector::cpu)));
        values.add(selector.networkPolicyEgress(GitLabNetworkPolicyEgressSelector::allow));
        values.add(selector.networkPolicyEnabled());
        values.add(selector.projectId());
        values.add(selector.updatedAt());
        values.add(selector.useKubernetesUserNamespaces());
        values.add(selector.workspacesPerUserQuota());
        values.add(selector.workspacesQuota());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkspacesAgentConfigSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkspacesAgentConfigSelectorImpl::new,
                GitLabWorkspacesAgentConfigSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        List.of("x"),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        List.of("x"),
                        List.of("x"),
                        "x",
                        List.of("x"),
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        1);
    }
}
