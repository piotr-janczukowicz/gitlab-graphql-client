package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiConfigGroupSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"jobs\":{\"nodes\": [{\"afterScript\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"size\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigGroupSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.jobs(Paging.first(1), GitLabCiConfigJobSelector::afterScript));
        values.add(selector.name());
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigGroupSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiConfigGroupSelectorImpl::new, GitLabCiConfigGroupSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(List.of("x")), false, null), "x", 1);
    }
}
