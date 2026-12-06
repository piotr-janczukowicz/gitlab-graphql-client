package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerableKubernetesResourceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"clusterId\":\"x\"" + "," + "\"containerName\":\"x\"" + "," + "\"kind\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"namespace\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabVulnerableKubernetesResourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agent(GitLabClusterAgentSelector::createdAt));
        values.add(selector.clusterId());
        values.add(selector.containerName());
        values.add(selector.kind());
        values.add(selector.name());
        values.add(selector.namespace());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabVulnerableKubernetesResourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabVulnerableKubernetesResourceSelectorImpl::new,
                GitLabVulnerableKubernetesResourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", "x", "x", "x", "x");
    }
}
