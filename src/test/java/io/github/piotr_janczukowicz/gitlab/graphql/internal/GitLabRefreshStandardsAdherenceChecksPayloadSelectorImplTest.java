package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStandardsAdherenceChecksStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRefreshStandardsAdherenceChecksPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adherenceChecksStatus\":{\"checksCompleted\": 1}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabRefreshStandardsAdherenceChecksPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adherenceChecksStatus(GitLabStandardsAdherenceChecksStatusSelector::checksCompleted));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRefreshStandardsAdherenceChecksPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRefreshStandardsAdherenceChecksPayloadSelectorImpl::new,
                GitLabRefreshStandardsAdherenceChecksPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", List.of("x"));
    }
}
