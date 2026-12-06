package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventsInstanceDestinationDenylistEventsDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabAuditEventsInstanceDestinationDenylistEventsDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAuditEventsInstanceDestinationDenylistEventsDeletePayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabAuditEventsInstanceDestinationDenylistEventsDeletePayloadSelectorImpl::new,
                        GitLabAuditEventsInstanceDestinationDenylistEventsDeletePayloadSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"));
    }
}
