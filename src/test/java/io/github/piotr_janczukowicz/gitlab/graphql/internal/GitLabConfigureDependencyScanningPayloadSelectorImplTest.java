package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabConfigureDependencyScanningPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"branch\":\"x\"" + "," + "\"clientMutationId\":\"x\"" + ","
            + "\"errors\":[\"x\"]" + "," + "\"successPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabConfigureDependencyScanningPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branch());
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.successPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabConfigureDependencyScanningPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabConfigureDependencyScanningPayloadSelectorImpl::new,
                GitLabConfigureDependencyScanningPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"), "x");
    }
}
