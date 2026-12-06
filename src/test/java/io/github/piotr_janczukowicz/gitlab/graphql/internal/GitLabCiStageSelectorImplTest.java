package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiGroupSelector;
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
class GitLabCiStageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"detailedStatus\":{\"deploymentDetailsPath\": \"x\"}" + ","
            + "\"groups\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + ","
            + "\"jobs\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"status\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiStageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.detailedStatus(GitLabDetailedStatusSelector::deploymentDetailsPath));
        values.add(selector.groups(Paging.first(1), GitLabCiGroupSelector::id));
        values.add(selector.id());
        values.add(selector.jobs(Paging.first(1), GitLabCiJobSelector::active));
        values.add(selector.name());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiStageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiStageSelectorImpl::new, GitLabCiStageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x");
    }
}
