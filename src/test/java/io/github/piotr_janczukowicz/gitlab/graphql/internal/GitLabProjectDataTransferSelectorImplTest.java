package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEgressNodeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDataTransferSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"egressNodes\":{\"nodes\": [{\"artifactsEgress\": \"1\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"totalEgress\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectDataTransferSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.egressNodes(Paging.first(1), GitLabEgressNodeSelector::artifactsEgress));
        values.add(selector.totalEgress());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectDataTransferSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectDataTransferSelectorImpl::new,
                GitLabProjectDataTransferSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(BigInteger.ONE), false, null), BigInteger.ONE);
    }
}
