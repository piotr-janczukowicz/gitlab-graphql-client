package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityLockedAncestorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminSetDuoAvailabilityPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminLocked\":true" + ","
            + "\"affectedAdminLockedDescendants\":{\"nodes\": [{\"fullPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"availability\":\"ALWAYS_ON\"" + "," + "\"clientMutationId\":\"x\"" + ","
            + "\"conflictingAncestor\":{\"fullPath\": \"x\"}" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAdminSetDuoAvailabilityPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminLocked());
        values.add(selector.affectedAdminLockedDescendants(
                Paging.first(1), GitLabAdminDuoAvailabilityLockedAncestorSelector::fullPath));
        values.add(selector.availability());
        values.add(selector.clientMutationId());
        values.add(selector.conflictingAncestor(GitLabAdminDuoAvailabilityLockedAncestorSelector::fullPath));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAdminSetDuoAvailabilityPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAdminSetDuoAvailabilityPayloadSelectorImpl::new,
                GitLabAdminSetDuoAvailabilityPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        new Connection<>(List.of("x"), false, null),
                        GitLabDuoAvailability.ALWAYS_ON,
                        "x",
                        "x",
                        List.of("x"));
    }
}
