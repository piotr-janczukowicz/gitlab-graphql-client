package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHeaderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHttpNamespaceFilterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabExternalAuditEventDestinationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"destinationUrl\":\"x\"" + ","
            + "\"eventTypeFilters\":[\"x\"]" + "," + "\"group\":{\"achievementsPath\": \"x\"}" + ","
            + "\"headers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"namespaceFilter\":{\"id\": \"x\"}" + ","
            + "\"verificationToken\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabExternalAuditEventDestinationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.destinationUrl());
        values.add(selector.eventTypeFilters());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.headers(Paging.first(1), GitLabAuditEventStreamingHeaderSelector::active));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.namespaceFilter(GitLabAuditEventStreamingHttpNamespaceFilterSelector::id));
        values.add(selector.verificationToken());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabExternalAuditEventDestinationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabExternalAuditEventDestinationSelectorImpl::new,
                GitLabExternalAuditEventDestinationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, "x", List.of("x"), "x", new Connection<>(List.of(true), false, null), "x", "x", "x", "x");
    }
}
