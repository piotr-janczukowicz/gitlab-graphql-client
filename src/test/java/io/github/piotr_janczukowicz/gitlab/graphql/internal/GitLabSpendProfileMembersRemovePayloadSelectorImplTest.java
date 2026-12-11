package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSpendProfileMembersRemovePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"notMembers\":[{\"userId\": \"x\"}]" + "," + "\"removedMembers\":[{\"userId\": \"x\"}]" + ","
            + "\"spendProfile\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabSpendProfileMembersRemovePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.notMembers(GitLabSubscriptionSpendProfileMemberSelector::userId));
        values.add(selector.removedMembers(GitLabSubscriptionSpendProfileMemberSelector::userId));
        values.add(selector.spendProfile(GitLabSubscriptionSpendProfileSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSpendProfileMembersRemovePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSpendProfileMembersRemovePayloadSelectorImpl::new,
                GitLabSpendProfileMembersRemovePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), List.of("x"), List.of("x"), "x");
    }
}
