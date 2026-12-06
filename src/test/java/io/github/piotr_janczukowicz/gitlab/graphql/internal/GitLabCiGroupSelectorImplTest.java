package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiGroupSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"detailedStatus\":{\"deploymentDetailsPath\": \"x\"}" + "," + "\"id\":\"x\"" + ","
                    + "\"jobs\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"name\":\"x\"" + "," + "\"size\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCiGroupSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.detailedStatus(GitLabDetailedStatusSelector::deploymentDetailsPath));
        values.add(selector.id());
        values.add(selector.jobs(Paging.first(1), GitLabCiJobSelector::active));
        values.add(selector.name());
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiGroupSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiGroupSelectorImpl::new, GitLabCiGroupSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", new Connection<>(List.of(true), false, null), "x", 1);
    }
}
