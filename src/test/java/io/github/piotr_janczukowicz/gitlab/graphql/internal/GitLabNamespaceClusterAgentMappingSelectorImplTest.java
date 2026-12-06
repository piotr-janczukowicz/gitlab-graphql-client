package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceClusterAgentMappingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clusterAgentId\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"creatorId\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"namespaceId\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabNamespaceClusterAgentMappingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clusterAgentId());
        values.add(selector.createdAt());
        values.add(selector.creatorId());
        values.add(selector.id());
        values.add(selector.namespaceId());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespaceClusterAgentMappingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNamespaceClusterAgentMappingSelectorImpl::new,
                GitLabNamespaceClusterAgentMappingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
