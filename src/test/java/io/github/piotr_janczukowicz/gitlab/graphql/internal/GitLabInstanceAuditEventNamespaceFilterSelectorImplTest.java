package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventStreamingDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceAuditEventNamespaceFilterSelectorImplTest {

    private static final String RESPONSE = "{" + "\"externalStreamingDestination\":{\"active\": true}" + ","
            + "\"id\":\"x\"" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabInstanceAuditEventNamespaceFilterSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.externalStreamingDestination(GitLabInstanceAuditEventStreamingDestinationSelector::active));
        values.add(selector.id());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabInstanceAuditEventNamespaceFilterSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabInstanceAuditEventNamespaceFilterSelectorImpl::new,
                GitLabInstanceAuditEventNamespaceFilterSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x");
    }
}
