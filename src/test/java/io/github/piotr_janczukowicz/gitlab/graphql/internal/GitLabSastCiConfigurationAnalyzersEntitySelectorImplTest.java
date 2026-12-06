package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationEntitySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSastCiConfigurationAnalyzersEntitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"enabled\":true" + ","
            + "\"label\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"variables\":{\"nodes\": [{\"defaultValue\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabSastCiConfigurationAnalyzersEntitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.enabled());
        values.add(selector.label());
        values.add(selector.name());
        values.add(selector.variables(Paging.first(1), GitLabSastCiConfigurationEntitySelector::defaultValue));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSastCiConfigurationAnalyzersEntitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSastCiConfigurationAnalyzersEntitySelectorImpl::new,
                GitLabSastCiConfigurationAnalyzersEntitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", "x", new Connection<>(List.of("x"), false, null));
    }
}
