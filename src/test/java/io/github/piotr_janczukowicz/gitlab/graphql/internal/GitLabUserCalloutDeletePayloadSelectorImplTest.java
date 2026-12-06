package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserCalloutDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"userCallout\":{\"dismissedAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitLabUserCalloutDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.userCallout(GitLabUserCalloutSelector::dismissedAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserCalloutDeletePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserCalloutDeletePayloadSelectorImpl::new,
                GitLabUserCalloutDeletePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), Instant.parse("2024-05-01T10:15:30Z"));
    }
}
