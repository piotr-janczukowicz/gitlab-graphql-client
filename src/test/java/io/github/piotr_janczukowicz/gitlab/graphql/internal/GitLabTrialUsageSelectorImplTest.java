package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabActiveTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsersUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTrialUsageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"activeTrial\":{\"endDate\": \"2024-05-01\"}" + "," + "\"usersUsage\":{\"creditsUsed\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabTrialUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeTrial(GitLabActiveTrialSelector::endDate));
        values.add(selector.usersUsage(GitLabTrialUsersUsageSelector::creditsUsed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTrialUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTrialUsageSelectorImpl::new, GitLabTrialUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), 1.5);
    }
}
