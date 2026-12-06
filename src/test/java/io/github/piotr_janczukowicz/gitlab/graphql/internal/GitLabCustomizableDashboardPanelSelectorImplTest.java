package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelTooltipSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelViewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardVisualizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomizableDashboardPanelSelectorImplTest {

    private static final String TEXT = "text";

    private static final String RESPONSE = "{" + "\"gridAttributes\":\"text\"" + "," + "\"queryOverrides\":\"text\""
            + "," + "\"title\":\"x\"" + "," + "\"titleIcon\":\"x\"" + "," + "\"tooltip\":{\"description\": \"x\"}" + ","
            + "\"views\":[{\"text\": \"x\"}]" + "," + "\"visualization\":{\"data\": \"text\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCustomizableDashboardPanelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.gridAttributes());
        values.add(selector.queryOverrides());
        values.add(selector.title());
        values.add(selector.titleIcon());
        values.add(selector.tooltip(GitLabCustomizableDashboardPanelTooltipSelector::description));
        values.add(selector.views(GitLabCustomizableDashboardPanelViewSelector::text));
        values.add(selector.visualization(GitLabCustomizableDashboardVisualizationSelector::data));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomizableDashboardPanelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomizableDashboardPanelSelectorImpl::new,
                GitLabCustomizableDashboardPanelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of(TEXT), GitLabJson.of(TEXT), "x", "x", "x", List.of("x"), GitLabJson.of(TEXT));
    }
}
