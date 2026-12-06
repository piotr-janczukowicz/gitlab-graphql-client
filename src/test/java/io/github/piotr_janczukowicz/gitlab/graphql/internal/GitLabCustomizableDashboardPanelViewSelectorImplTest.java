package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardVisualizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomizableDashboardPanelViewSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"text\":\"x\"" + "," + "\"visualization\":{\"data\": \"text\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCustomizableDashboardPanelViewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.text());
        values.add(selector.visualization(GitLabCustomizableDashboardVisualizationSelector::data));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomizableDashboardPanelViewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomizableDashboardPanelViewSelectorImpl::new,
                GitLabCustomizableDashboardPanelViewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabJson.of("text"));
    }
}
