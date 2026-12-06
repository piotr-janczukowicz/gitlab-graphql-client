package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeAllowlistEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobTokenScopeRemoveProjectPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ciJobTokenScope\":{\"groupAllowlistAutopopulatedIds\": [\"x\"]}"
            + "," + "\"ciJobTokenScopeAllowlistEntry\":{\"autopopulated\": true}" + "," + "\"clientMutationId\":\"x\""
            + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabCiJobTokenScopeRemoveProjectPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ciJobTokenScope(GitLabCiJobTokenScopeTypeSelector::groupAllowlistAutopopulatedIds));
        values.add(selector.ciJobTokenScopeAllowlistEntry(GitLabCiJobTokenScopeAllowlistEntrySelector::autopopulated));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobTokenScopeRemoveProjectPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobTokenScopeRemoveProjectPayloadSelectorImpl::new,
                GitLabCiJobTokenScopeRemoveProjectPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), true, "x", List.of("x"));
    }
}
