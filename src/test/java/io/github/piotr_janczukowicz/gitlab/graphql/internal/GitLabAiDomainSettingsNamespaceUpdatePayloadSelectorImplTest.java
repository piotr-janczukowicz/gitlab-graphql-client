package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiDomainSettingsNamespaceUpdatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"addedDomains\":[\"x\"]" + "," + "\"clientMutationId\":\"x\"" + ","
            + "\"errors\":[\"x\"]" + "," + "\"removedDomains\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabAiDomainSettingsNamespaceUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addedDomains());
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.removedDomains());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiDomainSettingsNamespaceUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiDomainSettingsNamespaceUpdatePayloadSelectorImpl::new,
                GitLabAiDomainSettingsNamespaceUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", List.of("x"), List.of("x"));
    }
}
