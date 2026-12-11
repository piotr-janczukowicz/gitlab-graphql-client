package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralUpstreamTestConnectionPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"httpStatus\":1" + "," + "\"passed\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralUpstreamTestConnectionPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.httpStatus());
        values.add(selector.passed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralUpstreamTestConnectionPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralUpstreamTestConnectionPayloadSelectorImpl::new,
                GitLabArtifactCentralUpstreamTestConnectionPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), 1, true);
    }
}
