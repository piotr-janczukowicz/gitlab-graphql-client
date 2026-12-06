package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsersUsageUsersFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTrialUsersUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"creditsUsed\":1.5" + "," + "\"totalUsersUsingCredits\":1" + ","
            + "\"users\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabTrialUsersUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.creditsUsed());
        values.add(selector.totalUsersUsingCredits());
        values.add(selector.users(
                Paging.first(1),
                GitLabTrialUsersUsageUsersFilterBuilder.builder().username("x").build(),
                GitLabTrialUsageUserSelector::avatarUrl));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabTrialUsersUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.users(Paging.first(1), GitLabTrialUsageUserSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTrialUsersUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTrialUsersUsageSelectorImpl::new,
                GitLabTrialUsersUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1, new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabTrialUsersUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTrialUsersUsageSelectorImpl::new,
                GitLabTrialUsersUsageSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
