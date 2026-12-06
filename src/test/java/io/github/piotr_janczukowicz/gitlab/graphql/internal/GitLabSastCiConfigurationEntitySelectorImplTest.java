package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationOptionsEntitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastUiComponentSize;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSastCiConfigurationEntitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"defaultValue\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"field\":\"x\"" + "," + "\"label\":\"x\"" + ","
            + "\"options\":{\"nodes\": [{\"label\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"size\":\"SMALL\"" + "," + "\"type\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSastCiConfigurationEntitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.defaultValue());
        values.add(selector.description());
        values.add(selector.field());
        values.add(selector.label());
        values.add(selector.options(Paging.first(1), GitLabSastCiConfigurationOptionsEntitySelector::label));
        values.add(selector.size());
        values.add(selector.type());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSastCiConfigurationEntitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSastCiConfigurationEntitySelectorImpl::new,
                GitLabSastCiConfigurationEntitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        GitLabSastUiComponentSize.SMALL,
                        "x",
                        "x");
    }
}
