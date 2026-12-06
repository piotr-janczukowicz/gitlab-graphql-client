package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateBoardPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"board\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCreateBoardPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.board(GitLabBoardSelector::createdAt));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCreateBoardPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCreateBoardPayloadSelectorImpl::new,
                GitLabCreateBoardPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", List.of("x"));
    }
}
