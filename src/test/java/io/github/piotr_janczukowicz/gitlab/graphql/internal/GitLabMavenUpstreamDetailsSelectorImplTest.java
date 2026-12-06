package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenRegistryUpstreamWithRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamCacheEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamRuleSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenUpstreamDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowRules\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + ","
            + "\"cacheEntries\":{\"nodes\": [{\"contentType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"cacheValidityHours\":1" + "," + "\"denyRules\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + ","
            + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"metadataCacheValidityHours\":1" + ","
            + "\"name\":\"x\"" + "," + "\"registriesCount\":1" + "," + "\"registryUpstreams\":[{\"id\": \"x\"}]" + ","
            + "\"rulesCount\":1" + "," + "\"url\":\"x\"" + "," + "\"username\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMavenUpstreamDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowRules(GitLabMavenUpstreamRuleSelector::createdAt));
        values.add(selector.cacheEntries(
                Paging.first(1),
                GitLabMavenUpstreamDetailsCacheEntriesFilterBuilder.builder()
                        .search("x")
                        .build(),
                GitLabMavenUpstreamCacheEntrySelector::contentType));
        values.add(selector.cacheValidityHours());
        values.add(selector.denyRules(GitLabMavenUpstreamRuleSelector::createdAt));
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.metadataCacheValidityHours());
        values.add(selector.name());
        values.add(selector.registriesCount());
        values.add(selector.registryUpstreams(GitLabMavenRegistryUpstreamWithRegistrySelector::id));
        values.add(selector.rulesCount());
        values.add(selector.url());
        values.add(selector.username());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMavenUpstreamDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cacheEntries(Paging.first(1), GitLabMavenUpstreamCacheEntrySelector::contentType));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenUpstreamDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenUpstreamDetailsSelectorImpl::new,
                GitLabMavenUpstreamDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(Instant.parse("2024-05-01T10:15:30Z")),
                        new Connection<>(List.of("x"), false, null),
                        1,
                        List.of(Instant.parse("2024-05-01T10:15:30Z")),
                        "x",
                        "x",
                        1,
                        "x",
                        1,
                        List.of("x"),
                        1,
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMavenUpstreamDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenUpstreamDetailsSelectorImpl::new,
                GitLabMavenUpstreamDetailsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
