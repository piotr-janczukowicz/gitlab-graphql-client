package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageFlowTypeInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionUsageUserSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"blockedStatus\":{\"blocked\": true}"
            + "," + "\"entityType\":\"x\"" + ","
            + "\"events\":{\"nodes\": [{\"billable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"usage\":{\"nonBillableCreditsUsed\": 1.5}" + ","
            + "\"usedFlowTypes\":[{\"id\": \"x\"}]" + "," + "\"username\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUsageUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.blockedStatus(GitLabSubscriptionUsageBlockedStatusSelector::blocked));
        values.add(selector.entityType());
        values.add(selector.events(
                Paging.first(1),
                GitLabSubscriptionUsageUserEventsFilterBuilder.builder()
                        .flowTypes(List.of("x"))
                        .includeNonBillable(true)
                        .build(),
                GitLabSubscriptionUsageUserEventSelector::billable));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.usage(GitLabSubscriptionUsageUserUsageSelector::nonBillableCreditsUsed));
        values.add(selector.usedFlowTypes(
                GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder.builder()
                        .includeNonBillable(true)
                        .build(),
                GitLabSubscriptionUsageFlowTypeInfoSelector::id));
        values.add(selector.username());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSubscriptionUsageUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.events(Paging.first(1), GitLabSubscriptionUsageUserEventSelector::billable));
        values.add(selector.usedFlowTypes(GitLabSubscriptionUsageFlowTypeInfoSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageUserSelectorImpl::new,
                GitLabSubscriptionUsageUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", true, "x", new Connection<>(List.of(true), false, null), "x", "x", 1.5, List.of("x"), "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageUserSelectorImpl::new,
                GitLabSubscriptionUsageUserSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null), List.of("x"));
    }
}
