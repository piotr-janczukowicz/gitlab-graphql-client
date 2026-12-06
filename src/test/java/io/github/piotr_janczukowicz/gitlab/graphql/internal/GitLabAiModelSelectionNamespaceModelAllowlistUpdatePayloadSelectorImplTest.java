package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowList\":{\"enabled\": true}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowList(GitLabAiModelSelectionAllowListSelector::enabled));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelectorImpl::new,
                        GitLabAiModelSelectionNamespaceModelAllowlistUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", List.of("x"));
    }
}
