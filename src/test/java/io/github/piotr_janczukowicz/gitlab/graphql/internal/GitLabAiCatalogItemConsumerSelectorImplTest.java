package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSoftwareFactorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAiCatalogItemConsumerSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"consumerKind\":\"DIRECT\"" + "," + "\"enabled\":true" + ","
            + "\"flowTrigger\":{\"active\": true}" + "," + "\"flowTriggers\":[{\"active\": true}]" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"item\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"organization\":{\"avatarUrl\": \"x\"}"
            + "," + "\"parentItemConsumer\":{\"consumerKind\": \"DIRECT\"}" + ","
            + "\"pinnedItemVersion\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"pinnedVersionPrefix\":\"x\""
            + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"serviceAccount\":{\"active\": true}"
            + "," + "\"softwareFactory\":{\"definitionUpdateAvailable\": true}" + ","
            + "\"userPermissions\":{\"adminAiCatalogItemConsumer\": true}" + ","
            + "\"variables\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogItemConsumerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.consumerKind());
        values.add(selector.enabled());
        values.add(selector.flowTrigger(GitLabAiFlowTriggerTypeSelector::active));
        values.add(selector.flowTriggers(GitLabAiFlowTriggerTypeSelector::active));
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.item(GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.organization(GitLabOrganizationSelector::avatarUrl));
        values.add(selector.parentItemConsumer(GitLabAiCatalogItemConsumerSelector::consumerKind));
        values.add(selector.pinnedItemVersion(GitLabAiCatalogItemVersionSelector::createdAt));
        values.add(selector.pinnedVersionPrefix());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.serviceAccount(GitLabUserCoreSelector::active));
        values.add(selector.softwareFactory(
                GitLabAiCatalogItemConsumerSoftwareFactorySelector::definitionUpdateAvailable));
        values.add(
                selector.userPermissions(GitLabAiCatalogItemConsumerPermissionsSelector::adminAiCatalogItemConsumer));
        values.add(selector.variables(GitLabAiCatalogItemConsumerVariableSelector::createdAt));
        values.add(selector.webPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogItemConsumerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogItemConsumerSelectorImpl::new,
                GitLabAiCatalogItemConsumerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiCatalogItemConsumerKind.DIRECT,
                        true,
                        true,
                        List.of(true),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        GitLabAiCatalogItemConsumerKind.DIRECT,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1.5,
                        true,
                        true,
                        true,
                        List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)),
                        "x");
    }
}
