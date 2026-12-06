package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentActivityEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentAuthorizationUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentTokenSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentUrlConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentWorkspacesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabConnectedAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityContainerImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspacesAgentConfigSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterAgentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"activityEvents\":{\"nodes\": [{\"kind\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"connections\":{\"nodes\": [{\"connectedAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdByUser\":{\"active\": true}" + ","
            + "\"id\":\"x\"" + "," + "\"isReceptive\":true" + "," + "\"name\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"tokens\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"urlConfigurations\":{\"nodes\": [{\"caCert\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"userAccessAuthorizations\":{\"config\": \"text\"}" + ","
            + "\"vulnerabilityImages\":{\"nodes\": [{\"name\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"webPath\":\"x\"" + ","
            + "\"workspaces\":{\"nodes\": [{\"actualState\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"workspacesAgentConfig\":{\"allowPrivilegeEscalation\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabClusterAgentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activityEvents(Paging.first(1), GitLabClusterAgentActivityEventSelector::kind));
        values.add(selector.connections(Paging.first(1), GitLabConnectedAgentSelector::connectedAt));
        values.add(selector.createdAt());
        values.add(selector.createdByUser(GitLabUserCoreSelector::active));
        values.add(selector.id());
        values.add(selector.isReceptive());
        values.add(selector.name());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.tokens(Paging.first(1), GitLabClusterAgentTokenSelector::createdAt));
        values.add(selector.updatedAt());
        values.add(selector.urlConfigurations(Paging.first(1), GitLabClusterAgentUrlConfigurationSelector::caCert));
        values.add(selector.userAccessAuthorizations(GitLabClusterAgentAuthorizationUserAccessSelector::config));
        values.add(selector.vulnerabilityImages(Paging.first(1), GitLabVulnerabilityContainerImageSelector::name));
        values.add(selector.webPath());
        values.add(selector.workspaces(
                Paging.first(1),
                GitLabClusterAgentWorkspacesFilterBuilder.builder()
                        .ids(List.of("x"))
                        .projectIds(List.of("x"))
                        .actualStates(List.of("x"))
                        .build(),
                GitLabWorkspaceSelector::actualState));
        values.add(selector.workspacesAgentConfig(GitLabWorkspacesAgentConfigSelector::allowPrivilegeEscalation));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabClusterAgentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.workspaces(Paging.first(1), GitLabWorkspaceSelector::actualState));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabClusterAgentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabClusterAgentSelectorImpl::new, GitLabClusterAgentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        true,
                        "x",
                        1.5,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of("x"), false, null),
                        GitLabJson.of("text"),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabClusterAgentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabClusterAgentSelectorImpl::new,
                GitLabClusterAgentSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
