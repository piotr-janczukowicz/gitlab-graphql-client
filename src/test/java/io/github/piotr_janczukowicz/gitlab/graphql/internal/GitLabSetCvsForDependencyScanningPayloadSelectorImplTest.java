package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetCvsForDependencyScanningPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"cvsForDependencyScanningEnabled\":true" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabSetCvsForDependencyScanningPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.cvsForDependencyScanningEnabled());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSetCvsForDependencyScanningPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSetCvsForDependencyScanningPayloadSelectorImpl::new,
                GitLabSetCvsForDependencyScanningPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, List.of("x"));
    }
}
