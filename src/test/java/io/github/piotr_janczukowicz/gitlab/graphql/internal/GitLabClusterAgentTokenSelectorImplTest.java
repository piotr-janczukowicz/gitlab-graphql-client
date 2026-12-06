package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentTokenStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterAgentTokenSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"clusterAgent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdByUser\":{\"active\": true}" + ","
            + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"lastUsedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"name\":\"x\"" + "," + "\"status\":\"ACTIVE\"" + "}";

    private static List<Object> readWithArguments(final GitLabClusterAgentTokenSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clusterAgent(GitLabClusterAgentSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.createdByUser(GitLabUserCoreSelector::active));
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.lastUsedAt());
        values.add(selector.name());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabClusterAgentTokenSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabClusterAgentTokenSelectorImpl::new,
                GitLabClusterAgentTokenSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        GitLabAgentTokenStatus.ACTIVE);
    }
}
