package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminClearDuoAvailabilityPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminLocked\":true" + "," + "\"availability\":\"ALWAYS_ON\"" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAdminClearDuoAvailabilityPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminLocked());
        values.add(selector.availability());
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAdminClearDuoAvailabilityPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAdminClearDuoAvailabilityPayloadSelectorImpl::new,
                GitLabAdminClearDuoAvailabilityPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, GitLabDuoAvailability.ALWAYS_ON, "x", List.of("x"));
    }
}
