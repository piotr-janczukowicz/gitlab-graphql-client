package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreRoleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyStoreTriggerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"availableRoles\":[{\"id\": \"x\"}]" + "," + "\"id\":\"x\"" + ","
            + "\"kind\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyStoreTriggerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.availableRoles(GitLabPolicyStoreRoleSelector::id));
        values.add(selector.id());
        values.add(selector.kind());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyStoreTriggerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyStoreTriggerSelectorImpl::new,
                GitLabPolicyStoreTriggerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", "x", "x");
    }
}
