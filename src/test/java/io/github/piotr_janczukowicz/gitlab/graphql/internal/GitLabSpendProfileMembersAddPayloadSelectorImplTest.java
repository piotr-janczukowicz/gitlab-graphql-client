package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileMovedMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSpendProfileMembersAddPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"addedMembers\":[{\"userId\": \"x\"}]" + ","
            + "\"alreadyMembers\":[{\"userId\": \"x\"}]" + "," + "\"clientMutationId\":\"x\"" + ","
            + "\"errors\":[\"x\"]" + "," + "\"memberErrors\":[{\"message\": \"x\"}]" + ","
            + "\"movedMembers\":[{\"userId\": \"x\"}]" + "," + "\"spendProfile\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabSpendProfileMembersAddPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addedMembers(GitLabSubscriptionSpendProfileMemberSelector::userId));
        values.add(selector.alreadyMembers(GitLabSubscriptionSpendProfileMemberSelector::userId));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.memberErrors(GitLabSubscriptionSpendProfileMemberErrorSelector::message));
        values.add(selector.movedMembers(GitLabSubscriptionSpendProfileMovedMemberSelector::userId));
        values.add(selector.spendProfile(GitLabSubscriptionSpendProfileSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSpendProfileMembersAddPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSpendProfileMembersAddPayloadSelectorImpl::new,
                GitLabSpendProfileMembersAddPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(List.of("x"), List.of("x"), "x", List.of("x"), List.of("x"), List.of("x"), "x");
    }
}
