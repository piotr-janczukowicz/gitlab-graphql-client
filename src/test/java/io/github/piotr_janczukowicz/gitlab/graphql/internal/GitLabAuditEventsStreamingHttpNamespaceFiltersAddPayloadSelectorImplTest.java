package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHttpNamespaceFilterSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"namespaceFilter\":{\"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.namespaceFilter(GitLabAuditEventStreamingHttpNamespaceFilterSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelectorImpl::new,
                GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
