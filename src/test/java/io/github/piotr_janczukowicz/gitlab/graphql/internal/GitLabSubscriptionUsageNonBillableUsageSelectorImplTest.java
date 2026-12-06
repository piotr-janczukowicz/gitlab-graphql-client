package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionUsageNonBillableUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dailyUsage\":[{\"creditsUsed\": 1.5}]" + "," + "\"productId\":\"x\""
            + "," + "\"skipReason\":\"x\"" + "," + "\"totalCreditsUsed\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUsageNonBillableUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dailyUsage(GitLabSubscriptionDailyUsageSelector::creditsUsed));
        values.add(selector.productId());
        values.add(selector.skipReason());
        values.add(selector.totalCreditsUsed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageNonBillableUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageNonBillableUsageSelectorImpl::new,
                GitLabSubscriptionUsageNonBillableUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1.5), "x", "x", 1.5);
    }
}
