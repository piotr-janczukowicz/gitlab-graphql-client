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
class GitLabClusterAgentUrlConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"caCert\":\"x\"" + "," + "\"clientCert\":\"x\"" + ","
            + "\"clusterAgent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"id\":\"x\"" + ","
            + "\"publicKey\":\"x\"" + "," + "\"tlsHost\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabClusterAgentUrlConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.caCert());
        values.add(selector.clientCert());
        values.add(selector.clusterAgent(GitLabClusterAgentSelector::createdAt));
        values.add(selector.id());
        values.add(selector.publicKey());
        values.add(selector.tlsHost());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabClusterAgentUrlConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabClusterAgentUrlConfigurationSelectorImpl::new,
                GitLabClusterAgentUrlConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", Instant.parse("2024-05-01T10:15:30Z"), "x", "x", "x", "x");
    }
}
