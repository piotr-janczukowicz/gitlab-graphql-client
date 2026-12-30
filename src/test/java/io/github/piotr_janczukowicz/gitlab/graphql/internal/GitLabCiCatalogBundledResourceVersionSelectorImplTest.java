package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogBundledComponentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogBundledResourceVersionSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"components\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"readmeHtml\":\"x\"" + ","
            + "\"releasedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogBundledResourceVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.components(Paging.first(1), GitLabCiCatalogBundledComponentSelector::description));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.readmeHtml());
        values.add(selector.releasedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogBundledResourceVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogBundledResourceVersionSelectorImpl::new,
                GitLabCiCatalogBundledResourceVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
