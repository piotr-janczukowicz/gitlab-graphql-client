package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commit\":\"x\"" + "," + "\"podName\":\"x\"" + ","
            + "\"podNamespace\":\"x\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAgentMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commit());
        values.add(selector.podName());
        values.add(selector.podNamespace());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAgentMetadataSelectorImpl::new, GitLabAgentMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
