package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContributionsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dimensions\":{\"createdAt\": \"2024-05-01\"}" + ","
            + "\"totalCount\":1" + "," + "\"usersCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabContributionsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dimensions(GitLabContributionsAggregationResponseDimensionsSelector::createdAt));
        values.add(selector.totalCount());
        values.add(selector.usersCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContributionsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContributionsAggregationResponseSelectorImpl::new,
                GitLabContributionsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), 1, 1);
    }
}
