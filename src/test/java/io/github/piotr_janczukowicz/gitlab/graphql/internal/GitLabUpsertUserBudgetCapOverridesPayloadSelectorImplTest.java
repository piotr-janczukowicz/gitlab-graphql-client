package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapUserOverrideSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpsertUserBudgetCapOverridesPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"userOverrides\":[{\"cap\": 1.5}]" + "}";

    private static List<Object> readWithArguments(
            final GitLabUpsertUserBudgetCapOverridesPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.userOverrides(GitLabSubscriptionBudgetCapUserOverrideSelector::cap));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUpsertUserBudgetCapOverridesPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUpsertUserBudgetCapOverridesPayloadSelectorImpl::new,
                GitLabUpsertUserBudgetCapOverridesPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), List.of(1.5));
    }
}
