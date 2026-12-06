package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamCacheEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerUpstreamDetailsSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"cacheEntries\":{\"nodes\": [{\"contentType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"cacheValidityHours\":1" + "," + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"registriesCount\":1" + "," + "\"registryUpstreams\":[{\"id\": \"x\"}]" + ","
            + "\"url\":\"x\"" + "," + "\"username\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerUpstreamDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cacheEntries(
                Paging.first(1),
                GitLabContainerUpstreamDetailsCacheEntriesFilterBuilder.builder()
                        .search("x")
                        .build(),
                GitLabContainerUpstreamCacheEntrySelector::contentType));
        values.add(selector.cacheValidityHours());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.registriesCount());
        values.add(selector.registryUpstreams(GitLabContainerRegistryUpstreamWithRegistrySelector::id));
        values.add(selector.url());
        values.add(selector.username());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabContainerUpstreamDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cacheEntries(Paging.first(1), GitLabContainerUpstreamCacheEntrySelector::contentType));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerUpstreamDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerUpstreamDetailsSelectorImpl::new,
                GitLabContainerUpstreamDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null), 1, "x", "x", "x", 1, List.of("x"), "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabContainerUpstreamDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerUpstreamDetailsSelectorImpl::new,
                GitLabContainerUpstreamDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
