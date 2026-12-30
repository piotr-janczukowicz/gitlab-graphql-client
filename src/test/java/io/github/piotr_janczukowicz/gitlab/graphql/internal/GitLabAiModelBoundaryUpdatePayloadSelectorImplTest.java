package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundarySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundaryUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"boundary\":{\"policyVersion\": 1}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAiModelBoundaryUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.boundary(GitLabAiModelBoundarySelector::policyVersion));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelBoundaryUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelBoundaryUpdatePayloadSelectorImpl::new,
                GitLabAiModelBoundaryUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", List.of("x"));
    }
}
