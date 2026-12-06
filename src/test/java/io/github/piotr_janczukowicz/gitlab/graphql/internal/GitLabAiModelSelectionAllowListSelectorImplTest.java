package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListModelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelSelectionAllowListSelectorImplTest {

    private static final String RESPONSE = "{" + "\"enabled\":true" + ","
            + "\"models\":{\"nodes\": [{\"allowed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabAiModelSelectionAllowListSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enabled());
        values.add(selector.models(Paging.first(1), GitLabAiModelSelectionAllowListModelSelector::allowed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelSelectionAllowListSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelSelectionAllowListSelectorImpl::new,
                GitLabAiModelSelectionAllowListSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, new Connection<>(List.of(true), false, null));
    }
}
