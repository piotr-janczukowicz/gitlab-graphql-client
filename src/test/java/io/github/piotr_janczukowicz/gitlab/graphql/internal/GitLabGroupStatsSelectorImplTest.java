package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupReleaseStatsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupStatsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"releaseStats\":{\"releasesCount\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabGroupStatsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.releaseStats(GitLabGroupReleaseStatsSelector::releasesCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupStatsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupStatsSelectorImpl::new, GitLabGroupStatsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1);
    }
}
