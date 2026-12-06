package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationAnalyzersEntitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationEntitySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSastCiConfigurationSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"analyzers\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"global\":{\"nodes\": [{\"defaultValue\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"pipeline\":{\"nodes\": [{\"defaultValue\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabSastCiConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.analyzers(Paging.first(1), GitLabSastCiConfigurationAnalyzersEntitySelector::description));
        values.add(selector.global(Paging.first(1), GitLabSastCiConfigurationEntitySelector::defaultValue));
        values.add(selector.pipeline(Paging.first(1), GitLabSastCiConfigurationEntitySelector::defaultValue));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSastCiConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSastCiConfigurationSelectorImpl::new,
                GitLabSastCiConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
