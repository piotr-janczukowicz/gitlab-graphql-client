package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"enabledNamespaces\":[{\"id\": \"x\"}]" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.enabledNamespaces(GitLabDevopsAdoptionEnabledNamespaceSelector::id));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelectorImpl::new,
                GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), List.of("x"));
    }
}
