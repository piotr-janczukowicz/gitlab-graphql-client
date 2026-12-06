package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageDailyUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dailyUsage\":[{\"creditsUsed\": 1.5}]" + "," + "\"productId\":\"x\""
            + "," + "\"skipReason\":\"x\"" + "," + "\"totalCreditsUsed\":1.5" + "}";

    private static List<Object> readWithArguments(
            final GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dailyUsage(GitLabSubscriptionUserCreditsUsageDailyUsageSelector::creditsUsed));
        values.add(selector.productId());
        values.add(selector.skipReason());
        values.add(selector.totalCreditsUsed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImpl::new,
                GitLabSubscriptionUserCreditsUsageNonBillableUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1.5), "x", "x", 1.5);
    }
}
