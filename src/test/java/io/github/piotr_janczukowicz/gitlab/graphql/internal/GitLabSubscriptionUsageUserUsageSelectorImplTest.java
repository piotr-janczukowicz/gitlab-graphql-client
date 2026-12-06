package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabSubscriptionUsageUserUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"creditsUsed\":1.5" + "," + "\"monthlyCommitmentCreditsUsed\":1.5"
            + "," + "\"monthlyWaiverCreditsUsed\":1.5" + "," + "\"nonBillableCreditsUsed\":1.5" + ","
            + "\"overageCreditsUsed\":1.5" + "," + "\"paidTierTrialCreditsUsed\":1.5" + "," + "\"totalCredits\":1.5"
            + "," + "\"totalCreditsUsed\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUsageUserUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.creditsUsed());
        values.add(selector.monthlyCommitmentCreditsUsed());
        values.add(selector.monthlyWaiverCreditsUsed());
        values.add(selector.nonBillableCreditsUsed());
        values.add(selector.overageCreditsUsed());
        values.add(selector.paidTierTrialCreditsUsed());
        values.add(selector.totalCredits());
        values.add(selector.totalCreditsUsed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageUserUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageUserUsageSelectorImpl::new,
                GitLabSubscriptionUsageUserUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5);
    }
}
