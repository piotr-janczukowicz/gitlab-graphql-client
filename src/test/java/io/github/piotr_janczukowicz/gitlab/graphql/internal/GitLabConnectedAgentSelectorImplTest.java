package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentVersionWarningSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabConnectedAgentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"connectedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"connectionId\":\"1\"" + "," + "\"metadata\":{\"commit\": \"x\"}" + ","
            + "\"warnings\":[{\"version\": {\"message\": \"x\"}}]" + "}";

    private static List<Object> readWithArguments(final GitLabConnectedAgentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.connectedAt());
        values.add(selector.connectionId());
        values.add(selector.metadata(GitLabAgentMetadataSelector::commit));
        values.add(selector.warnings(child -> child.version(GitLabAgentVersionWarningSelector::message)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabConnectedAgentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabConnectedAgentSelectorImpl::new,
                GitLabConnectedAgentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), BigInteger.ONE, "x", List.of("x"));
    }
}
