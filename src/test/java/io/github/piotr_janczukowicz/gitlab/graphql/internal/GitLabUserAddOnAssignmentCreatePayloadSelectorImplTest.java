package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserAddOnAssignmentCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"addOnPurchase\":{\"assignedQuantity\": 1}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabUserAddOnAssignmentCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addOnPurchase(GitLabAddOnPurchaseSelector::assignedQuantity));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.user(GitLabAddOnUserSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserAddOnAssignmentCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserAddOnAssignmentCreatePayloadSelectorImpl::new,
                GitLabUserAddOnAssignmentCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", List.of("x"), true);
    }
}
