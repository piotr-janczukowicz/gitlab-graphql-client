package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDailyUsageSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionMonthlyCommitmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionMonthlyWaiverSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionOverageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionPaidTierTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageDailyUsageFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageNonBillableUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageProductSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUsersUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabSubscriptionUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"budgetCaps\":{\"dailyCap\": 1.5}" + ","
            + "\"canAcceptOverageTerms\":true" + "," + "\"creditsUsed\":1.5" + "," + "\"dailyAverage\":1.5" + ","
            + "\"dailyUsage\":[{\"creditsUsed\": 1.5}]" + "," + "\"dapPromoEnabled\":true" + "," + "\"enabled\":true"
            + "," + "\"endDate\":\"2024-05-01\"" + "," + "\"isOutdatedClient\":true" + ","
            + "\"lastEventTransactionAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"monthlyCommitment\":{\"creditsUsed\": 1.5}" + "," + "\"monthlyWaiver\":{\"creditsUsed\": 1.5}" + ","
            + "\"nonBillableUsage\":[{\"productId\": \"x\"}]" + "," + "\"overage\":{\"creditsUsed\": 1.5}" + ","
            + "\"overageTermsAccepted\":true" + "," + "\"paidTierTrial\":{\"isActive\": true}" + ","
            + "\"products\":[{\"creditsUsed\": 1.5}]" + "," + "\"purchaseCreditsPath\":\"x\"" + ","
            + "\"startDate\":\"2024-05-01\"" + "," + "\"subscriptionPortalUsageDashboardUrl\":\"x\"" + ","
            + "\"usersUsage\":{\"totalActiveUsers\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.budgetCaps(GitLabSubscriptionBudgetCapsSelector::dailyCap));
        values.add(selector.canAcceptOverageTerms());
        values.add(selector.creditsUsed());
        values.add(selector.dailyAverage());
        values.add(selector.dailyUsage(
                GitLabSubscriptionUsageDailyUsageFilterBuilder.builder()
                        .limit(1)
                        .sort(GitLabDailyUsageSort.DATE_ASC)
                        .build(),
                GitLabSubscriptionDailyUsageSelector::creditsUsed));
        values.add(selector.dapPromoEnabled());
        values.add(selector.enabled());
        values.add(selector.endDate());
        values.add(selector.isOutdatedClient());
        values.add(selector.lastEventTransactionAt());
        values.add(selector.monthlyCommitment(GitLabSubscriptionMonthlyCommitmentSelector::creditsUsed));
        values.add(selector.monthlyWaiver(GitLabSubscriptionMonthlyWaiverSelector::creditsUsed));
        values.add(selector.nonBillableUsage(GitLabSubscriptionUsageNonBillableUsageSelector::productId));
        values.add(selector.overage(GitLabSubscriptionOverageSelector::creditsUsed));
        values.add(selector.overageTermsAccepted());
        values.add(selector.paidTierTrial(GitLabSubscriptionPaidTierTrialSelector::isActive));
        values.add(selector.products(GitLabSubscriptionUsageProductSelector::creditsUsed));
        values.add(selector.purchaseCreditsPath());
        values.add(selector.startDate());
        values.add(selector.subscriptionPortalUsageDashboardUrl());
        values.add(selector.usersUsage(GitLabSubscriptionUsageUsersUsageSelector::totalActiveUsers));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSubscriptionUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dailyUsage(GitLabSubscriptionDailyUsageSelector::creditsUsed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageSelectorImpl::new,
                GitLabSubscriptionUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5,
                        true,
                        1.5,
                        1.5,
                        List.of(1.5),
                        true,
                        true,
                        LocalDate.of(2024, 5, 1),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1.5,
                        1.5,
                        List.of("x"),
                        1.5,
                        true,
                        true,
                        List.of(1.5),
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageSelectorImpl::new,
                GitLabSubscriptionUsageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(1.5));
    }
}
