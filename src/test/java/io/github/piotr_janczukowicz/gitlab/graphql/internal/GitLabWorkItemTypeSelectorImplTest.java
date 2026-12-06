package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"archived\":true" + "," + "\"canPromoteToObjective\":true" + ","
            + "\"canUserCreateItems\":true" + "," + "\"enabled\":true" + ","
            + "\"enabledByDefaultForNewNamespaces\":true" + "," + "\"iconName\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"isConfigurable\":true" + "," + "\"isFilterableBoardView\":true" + "," + "\"isFilterableListView\":true"
            + "," + "\"isGroupWorkItemType\":true" + "," + "\"isIncidentManagement\":true" + ","
            + "\"isServiceDesk\":true" + "," + "\"name\":\"x\"" + ","
            + "\"supportedConversionTypes\":[{\"archived\": true}]" + "," + "\"supportsMoveAction\":true" + ","
            + "\"supportsRoadmapView\":true" + "," + "\"unavailableWidgetsOnConversion\":[{\"type\": \"AGENT_PLAN\"}]"
            + "," + "\"useIssueView\":true" + "," + "\"visibleInSettings\":true" + ","
            + "\"widgetDefinitions\":[{\"type\": \"AGENT_PLAN\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.archived());
        values.add(selector.canPromoteToObjective());
        values.add(selector.canUserCreateItems());
        values.add(selector.enabled());
        values.add(selector.enabledByDefaultForNewNamespaces());
        values.add(selector.iconName());
        values.add(selector.id());
        values.add(selector.isConfigurable());
        values.add(selector.isFilterableBoardView());
        values.add(selector.isFilterableListView());
        values.add(selector.isGroupWorkItemType());
        values.add(selector.isIncidentManagement());
        values.add(selector.isServiceDesk());
        values.add(selector.name());
        values.add(selector.supportedConversionTypes(GitLabWorkItemTypeSelector::archived));
        values.add(selector.supportsMoveAction());
        values.add(selector.supportsRoadmapView());
        values.add(selector.unavailableWidgetsOnConversion("x", GitLabWorkItemWidgetDefinitionSelector::type));
        values.add(selector.useIssueView());
        values.add(selector.visibleInSettings());
        values.add(selector.widgetDefinitions(GitLabWorkItemWidgetDefinitionSelector::type));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabWorkItemTypeSelectorImpl::new, GitLabWorkItemTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        List.of(true),
                        true,
                        true,
                        List.of(GitLabWorkItemWidgetType.AGENT_PLAN),
                        true,
                        true,
                        List.of(GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
