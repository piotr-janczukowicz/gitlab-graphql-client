package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogResourceComponentUsageDetailSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"component\":{\"description\": \"x\"}" + "," + "\"lastUsedDate\":\"2024-05-01\"" + ","
                    + "\"outdated\":true" + "," + "\"version\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabCiCatalogResourceComponentUsageDetailSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.component(GitLabCiCatalogResourceComponentSelector::description));
        values.add(selector.lastUsedDate());
        values.add(selector.outdated());
        values.add(selector.version(GitLabCiCatalogResourceVersionSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceComponentUsageDetailSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceComponentUsageDetailSelectorImpl::new,
                GitLabCiCatalogResourceComponentUsageDetailSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", LocalDate.of(2024, 5, 1), true, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
