package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeAllowlistEntrySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobTokenScopeAllowlistSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"groupsAllowlist\":{\"nodes\": [{\"autopopulated\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projectsAllowlist\":{\"nodes\": [{\"autopopulated\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabCiJobTokenScopeAllowlistSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.groupsAllowlist(Paging.first(1), GitLabCiJobTokenScopeAllowlistEntrySelector::autopopulated));
        values.add(selector.projectsAllowlist(
                Paging.first(1), GitLabCiJobTokenScopeAllowlistEntrySelector::autopopulated));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobTokenScopeAllowlistSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobTokenScopeAllowlistSelectorImpl::new,
                GitLabCiJobTokenScopeAllowlistSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null), new Connection<>(List.of(true), false, null));
    }
}
