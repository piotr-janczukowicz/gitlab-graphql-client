package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMembersFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionSpendProfileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"isDefault\":true" + ","
            + "\"members\":{\"nodes\": [{\"userId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"membersCount\":1" + "," + "\"name\":\"x\"" + "," + "\"sharedCap\":1.5" + ","
            + "\"sharedCapEnabled\":true" + "," + "\"sharedCreditsUsed\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionSpendProfileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.isDefault());
        values.add(selector.members(
                Paging.first(1),
                GitLabSubscriptionSpendProfileMembersFilterBuilder.builder()
                        .userIds(List.of("x"))
                        .build(),
                GitLabSubscriptionSpendProfileMemberSelector::userId));
        values.add(selector.membersCount());
        values.add(selector.name());
        values.add(selector.sharedCap());
        values.add(selector.sharedCapEnabled());
        values.add(selector.sharedCreditsUsed());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSubscriptionSpendProfileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.members(Paging.first(1), GitLabSubscriptionSpendProfileMemberSelector::userId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionSpendProfileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionSpendProfileSelectorImpl::new,
                GitLabSubscriptionSpendProfileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", true, new Connection<>(List.of("x"), false, null), 1, "x", 1.5, true, 1.5);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSubscriptionSpendProfileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionSpendProfileSelectorImpl::new,
                GitLabSubscriptionSpendProfileSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
