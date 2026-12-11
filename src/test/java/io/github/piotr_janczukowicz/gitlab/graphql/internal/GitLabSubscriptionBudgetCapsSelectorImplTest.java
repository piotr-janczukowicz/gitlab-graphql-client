package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapUserOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionBudgetCapsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dailyCap\":1.5" + "," + "\"dailyCapEnabled\":true" + ","
            + "\"flatUserCap\":1.5" + "," + "\"flatUserCapEnabled\":true" + "," + "\"spendProfile\":{\"id\": \"x\"}"
            + "," + "\"spendProfiles\":[{\"id\": \"x\"}]" + "," + "\"subscriptionCap\":1.5" + ","
            + "\"subscriptionCapEnabled\":true" + ","
            + "\"userOverrides\":{\"nodes\": [{\"cap\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionBudgetCapsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dailyCap());
        values.add(selector.dailyCapEnabled());
        values.add(selector.flatUserCap());
        values.add(selector.flatUserCapEnabled());
        values.add(selector.spendProfile("x", GitLabSubscriptionSpendProfileSelector::id));
        values.add(selector.spendProfiles(GitLabSubscriptionSpendProfileSelector::id));
        values.add(selector.subscriptionCap());
        values.add(selector.subscriptionCapEnabled());
        values.add(selector.userOverrides(
                Paging.first(1),
                GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder.builder()
                        .userIds(List.of("x"))
                        .build(),
                GitLabSubscriptionBudgetCapUserOverrideSelector::cap));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSubscriptionBudgetCapsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.userOverrides(Paging.first(1), GitLabSubscriptionBudgetCapUserOverrideSelector::cap));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionBudgetCapsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionBudgetCapsSelectorImpl::new,
                GitLabSubscriptionBudgetCapsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5,
                        true,
                        1.5,
                        true,
                        "x",
                        List.of("x"),
                        1.5,
                        true,
                        new Connection<>(List.of(1.5), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSubscriptionBudgetCapsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionBudgetCapsSelectorImpl::new,
                GitLabSubscriptionBudgetCapsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1.5), false, null));
    }
}
