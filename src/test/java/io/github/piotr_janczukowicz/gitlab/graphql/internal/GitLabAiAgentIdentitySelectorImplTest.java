package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAgentIdentityStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiExternalAgentType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiAgentIdentitySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"agentType\":\"CLAUDE_CODE\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"lastSyncedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}"
            + "," + "\"revokedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"sessionCount\":1" + ","
            + "\"status\":\"ACTIVE\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabAiAgentIdentitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentType());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.lastSyncedAt());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.revokedAt());
        values.add(selector.sessionCount());
        values.add(selector.status());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiAgentIdentitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiAgentIdentitySelectorImpl::new,
                GitLabAiAgentIdentitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiExternalAgentType.CLAUDE_CODE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        GitLabAiAgentIdentityStatus.ACTIVE,
                        true);
    }
}
