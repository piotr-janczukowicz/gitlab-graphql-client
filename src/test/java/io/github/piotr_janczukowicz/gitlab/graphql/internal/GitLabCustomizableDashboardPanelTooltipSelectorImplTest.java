package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomizableDashboardPanelTooltipSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"descriptionLink\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCustomizableDashboardPanelTooltipSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.descriptionLink());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomizableDashboardPanelTooltipSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomizableDashboardPanelTooltipSelectorImpl::new,
                GitLabCustomizableDashboardPanelTooltipSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
