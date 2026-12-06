package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserAddOnAssignmentBulkCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"addOnPurchase\":{\"assignedQuantity\": 1}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"users\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(
            final GitLabUserAddOnAssignmentBulkCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addOnPurchase(GitLabAddOnPurchaseSelector::assignedQuantity));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.users(Paging.first(1), GitLabAddOnUserSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserAddOnAssignmentBulkCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserAddOnAssignmentBulkCreatePayloadSelectorImpl::new,
                GitLabUserAddOnAssignmentBulkCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", List.of("x"), new Connection<>(List.of(true), false, null));
    }
}
