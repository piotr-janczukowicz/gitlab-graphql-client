package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterAgentAuthorizationCiAccessSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"agent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"config\":\"text\"" + "}";

    private static List<Object> readWithArguments(final GitLabClusterAgentAuthorizationCiAccessSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agent(GitLabClusterAgentSelector::createdAt));
        values.add(selector.config());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabClusterAgentAuthorizationCiAccessSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabClusterAgentAuthorizationCiAccessSelectorImpl::new,
                GitLabClusterAgentAuthorizationCiAccessSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), GitLabJson.of("text"));
    }
}
