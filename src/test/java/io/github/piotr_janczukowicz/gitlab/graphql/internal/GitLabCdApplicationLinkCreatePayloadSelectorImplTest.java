package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdApplicationLinkCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"applicationLink\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCdApplicationLinkCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.applicationLink(GitLabCdApplicationLinkSelector::createdAt));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdApplicationLinkCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdApplicationLinkCreatePayloadSelectorImpl::new,
                GitLabCdApplicationLinkCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", List.of("x"));
    }
}
