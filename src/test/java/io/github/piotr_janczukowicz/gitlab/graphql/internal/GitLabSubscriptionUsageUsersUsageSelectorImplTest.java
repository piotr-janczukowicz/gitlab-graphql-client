package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionDailyUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUsersUsageUsersFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabSubscriptionUsageUsersUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"creditsUsed\":1.5" + "," + "\"dailyUsage\":[{\"creditsUsed\": 1.5}]"
            + "," + "\"totalActiveUsers\":1" + "," + "\"totalUsersUsingCredits\":1" + ","
            + "\"totalUsersUsingMonthlyCommitment\":1" + "," + "\"totalUsersUsingOverage\":1" + ","
            + "\"users\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUsageUsersUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.creditsUsed());
        values.add(selector.dailyUsage(GitLabSubscriptionDailyUsageSelector::creditsUsed));
        values.add(selector.totalActiveUsers());
        values.add(selector.totalUsersUsingCredits());
        values.add(selector.totalUsersUsingMonthlyCommitment());
        values.add(selector.totalUsersUsingOverage());
        values.add(selector.users(
                Paging.first(1),
                GitLabSubscriptionUsageUsersUsageUsersFilterBuilder.builder()
                        .searchQuery("x")
                        .sort(GitLabSubscriptionUsageUserSort.NAME_ASC)
                        .username("x")
                        .build(),
                GitLabSubscriptionUsageUserSelector::avatarUrl));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSubscriptionUsageUsersUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.users(Paging.first(1), GitLabSubscriptionUsageUserSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageUsersUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageUsersUsageSelectorImpl::new,
                GitLabSubscriptionUsageUsersUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, List.of(1.5), 1, 1, 1, 1, new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageUsersUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageUsersUsageSelectorImpl::new,
                GitLabSubscriptionUsageUsersUsageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
