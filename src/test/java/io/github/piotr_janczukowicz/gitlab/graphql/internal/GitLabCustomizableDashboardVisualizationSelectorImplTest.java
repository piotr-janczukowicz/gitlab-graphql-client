package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomizableDashboardVisualizationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"data\":\"text\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"options\":\"text\"" + "," + "\"slug\":\"x\"" + "," + "\"type\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCustomizableDashboardVisualizationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.data());
        values.add(selector.errors());
        values.add(selector.options());
        values.add(selector.slug());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomizableDashboardVisualizationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomizableDashboardVisualizationSelectorImpl::new,
                GitLabCustomizableDashboardVisualizationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), List.of("x"), GitLabJson.of("text"), "x", "x");
    }
}
