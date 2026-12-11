package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledResourceVersionsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogBundledResourceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"fullPath\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"latestReleasedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"latestVersionName\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"serverFqdn\":\"x\"" + ","
            + "\"versions\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogBundledResourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.latestReleasedAt());
        values.add(selector.latestVersionName());
        values.add(selector.name());
        values.add(selector.serverFqdn());
        values.add(selector.versions(
                Paging.first(1),
                GitLabCiCatalogBundledResourceVersionsFilterBuilder.builder()
                        .name("x")
                        .search("x")
                        .build(),
                GitLabCiCatalogBundledResourceVersionSelector::id));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCiCatalogBundledResourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.versions(Paging.first(1), GitLabCiCatalogBundledResourceVersionSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogBundledResourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogBundledResourceSelectorImpl::new,
                GitLabCiCatalogBundledResourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCiCatalogBundledResourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogBundledResourceSelectorImpl::new,
                GitLabCiCatalogBundledResourceSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
