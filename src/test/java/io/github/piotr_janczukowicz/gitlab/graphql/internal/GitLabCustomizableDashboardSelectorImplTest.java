package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardGridHeight;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomizableDashboardSelectorImplTest {

    private static final String RESPONSE = "{" + "\"category\":\"ANALYTICS\"" + ","
            + "\"configurationProject\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"description\":\"x\"" + ","
            + "\"errors\":[\"x\"]" + "," + "\"filters\":\"text\"" + "," + "\"gridHeight\":\"DEFAULT\"" + ","
            + "\"panels\":{\"nodes\": [{\"gridAttributes\": \"text\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"slug\":\"x\"" + "," + "\"status\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"userDefined\":true"
            + "}";

    private static List<Object> readWithArguments(final GitLabCustomizableDashboardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.category());
        values.add(selector.configurationProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.description());
        values.add(selector.errors());
        values.add(selector.filters());
        values.add(selector.gridHeight());
        values.add(selector.panels(Paging.first(1), GitLabCustomizableDashboardPanelSelector::gridAttributes));
        values.add(selector.slug());
        values.add(selector.status());
        values.add(selector.title());
        values.add(selector.userDefined());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomizableDashboardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomizableDashboardSelectorImpl::new,
                GitLabCustomizableDashboardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabCustomizableDashboardCategory.ANALYTICS,
                        1.5,
                        "x",
                        List.of("x"),
                        GitLabJson.of("text"),
                        GitLabCustomizableDashboardGridHeight.DEFAULT,
                        new Connection<>(List.of(GitLabJson.of("text")), false, null),
                        "x",
                        "x",
                        "x",
                        true);
    }
}
