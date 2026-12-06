package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentTokenSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterAgentActivityEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agentToken\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"kind\":\"x\"" + "," + "\"level\":\"x\"" + "," + "\"recordedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabClusterAgentActivityEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentToken(GitLabClusterAgentTokenSelector::createdAt));
        values.add(selector.kind());
        values.add(selector.level());
        values.add(selector.recordedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabClusterAgentActivityEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabClusterAgentActivityEventSelectorImpl::new,
                GitLabClusterAgentActivityEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"), "x", "x", Instant.parse("2024-05-01T10:15:30Z"), true);
    }
}
