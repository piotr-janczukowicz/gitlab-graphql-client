package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerEventType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserDuoStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"disabled\":true" + "," + "\"disabledReason\":\"x\"" + ","
            + "\"flowTriggerEvents\":[\"MENTION\"]" + "}";

    private static List<Object> readWithArguments(final GitLabUserDuoStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.disabled());
        values.add(selector.disabledReason());
        values.add(selector.flowTriggerEvents());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserDuoStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabUserDuoStatusSelectorImpl::new, GitLabUserDuoStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", List.of(GitLabAiFlowTriggerEventType.MENTION));
    }
}
