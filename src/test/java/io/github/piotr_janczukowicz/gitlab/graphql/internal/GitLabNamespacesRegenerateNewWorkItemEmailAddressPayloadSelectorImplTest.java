package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespacesRegenerateNewWorkItemEmailAddressPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"namespace\":{\"achievementsPath\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabNamespacesRegenerateNewWorkItemEmailAddressPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespacesRegenerateNewWorkItemEmailAddressPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNamespacesRegenerateNewWorkItemEmailAddressPayloadSelectorImpl::new,
                GitLabNamespacesRegenerateNewWorkItemEmailAddressPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
