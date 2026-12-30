package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageFlowTypeInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageCapUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageNonBillableUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUserCreditsUsageProductSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabSubscriptionUserCreditsUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"applicableCaps\":{\"daily\": {\"creditsUsed\": 1.5}}" + ","
            + "\"blockedStatus\":{\"blocked\": true}" + "," + "\"creditsUsed\":1.5" + ","
            + "\"dailyUsage\":[{\"creditsUsed\": 1.5}]" + "," + "\"enabled\":true" + "," + "\"endDate\":\"2024-05-01\""
            + "," + "\"isOutdatedClient\":true" + "," + "\"lastEventTransactionAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"nonBillableUsage\":[{\"productId\": \"x\"}]" + "," + "\"products\":[{\"id\": \"x\"}]" + ","
            + "\"startDate\":\"2024-05-01\"" + "," + "\"usedFlowTypes\":[{\"id\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUserCreditsUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.applicableCaps(
                child -> child.daily(GitLabSubscriptionUserCreditsUsageCapUsageSelector::creditsUsed)));
        values.add(selector.blockedStatus(GitLabSubscriptionUsageBlockedStatusSelector::blocked));
        values.add(selector.creditsUsed());
        values.add(selector.dailyUsage(GitLabSubscriptionUserCreditsUsageDailyUsageSelector::creditsUsed));
        values.add(selector.enabled());
        values.add(selector.endDate());
        values.add(selector.isOutdatedClient());
        values.add(selector.lastEventTransactionAt());
        values.add(selector.nonBillableUsage(GitLabSubscriptionUserCreditsUsageNonBillableUsageSelector::productId));
        values.add(selector.products(GitLabSubscriptionUserCreditsUsageProductSelector::id));
        values.add(selector.startDate());
        values.add(selector.usedFlowTypes(GitLabSubscriptionUsageFlowTypeInfoSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUserCreditsUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUserCreditsUsageSelectorImpl::new,
                GitLabSubscriptionUserCreditsUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5,
                        true,
                        1.5,
                        List.of(1.5),
                        true,
                        LocalDate.of(2024, 5, 1),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"),
                        List.of("x"),
                        LocalDate.of(2024, 5, 1),
                        List.of("x"));
    }
}
