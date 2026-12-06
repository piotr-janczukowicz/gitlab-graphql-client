package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionPaidTierTrialSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"dailyUsage\":[{\"creditsUsed\": 1.5}]" + "," + "\"isActive\":true" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionPaidTierTrialSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dailyUsage(GitLabSubscriptionDailyUsageSelector::creditsUsed));
        values.add(selector.isActive());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionPaidTierTrialSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionPaidTierTrialSelectorImpl::new,
                GitLabSubscriptionPaidTierTrialSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1.5), true);
    }
}
