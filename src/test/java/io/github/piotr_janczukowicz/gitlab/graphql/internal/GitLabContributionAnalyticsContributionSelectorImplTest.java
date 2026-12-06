package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContributionAnalyticsContributionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"issuesClosed\":1" + "," + "\"issuesCreated\":1" + ","
            + "\"mergeRequestsApproved\":1" + "," + "\"mergeRequestsClosed\":1" + "," + "\"mergeRequestsCreated\":1"
            + "," + "\"mergeRequestsMerged\":1" + "," + "\"repoPushed\":1" + "," + "\"totalEvents\":1" + ","
            + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabContributionAnalyticsContributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.issuesClosed());
        values.add(selector.issuesCreated());
        values.add(selector.mergeRequestsApproved());
        values.add(selector.mergeRequestsClosed());
        values.add(selector.mergeRequestsCreated());
        values.add(selector.mergeRequestsMerged());
        values.add(selector.repoPushed());
        values.add(selector.totalEvents());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContributionAnalyticsContributionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContributionAnalyticsContributionSelectorImpl::new,
                GitLabContributionAnalyticsContributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, 1, 1, 1, true);
    }
}
