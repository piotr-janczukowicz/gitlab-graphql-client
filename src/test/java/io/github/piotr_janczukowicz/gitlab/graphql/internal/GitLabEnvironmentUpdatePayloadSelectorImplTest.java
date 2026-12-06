package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEnvironmentUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"environment\":{\"autoDeleteAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabEnvironmentUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.environment(GitLabEnvironmentSelector::autoDeleteAt));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEnvironmentUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEnvironmentUpdatePayloadSelectorImpl::new,
                GitLabEnvironmentUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), List.of("x"));
    }
}
