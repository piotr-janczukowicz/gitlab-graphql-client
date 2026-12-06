package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceConnectedAgentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"activeCount\":1" + "," + "\"agentType\":\"x\"" + ","
            + "\"identityCount\":1" + "," + "\"lastSessionAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"revokedCount\":1"
            + "," + "\"sessionCount\":1" + "," + "\"userCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceConnectedAgentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeCount());
        values.add(selector.agentType());
        values.add(selector.identityCount());
        values.add(selector.lastSessionAt());
        values.add(selector.revokedCount());
        values.add(selector.sessionCount());
        values.add(selector.userCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceConnectedAgentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceConnectedAgentSelectorImpl::new,
                GitLabAiGovernanceConnectedAgentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", 1, Instant.parse("2024-05-01T10:15:30Z"), 1, 1, 1);
    }
}
