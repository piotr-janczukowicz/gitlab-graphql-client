package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAuditEventNamespaceFilterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupAuditEventStreamingDestinationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"category\":\"x\"" + ","
            + "\"config\":\"text\"" + "," + "\"eventTypeFilters\":[\"x\"]" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"namespaceFilters\":[{\"id\": \"x\"}]" + "," + "\"secretToken\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabGroupAuditEventStreamingDestinationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.category());
        values.add(selector.config());
        values.add(selector.eventTypeFilters());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.namespaceFilters(GitLabGroupAuditEventNamespaceFilterSelector::id));
        values.add(selector.secretToken());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupAuditEventStreamingDestinationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupAuditEventStreamingDestinationSelectorImpl::new,
                GitLabGroupAuditEventStreamingDestinationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, "x", GitLabJson.of("text"), List.of("x"), "x", "x", "x", List.of("x"), "x");
    }
}
