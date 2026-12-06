package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogResourceComponentUsageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"lastUsedDate\":\"2024-05-01\"" + "," + "\"name\":\"x\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogResourceComponentUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastUsedDate());
        values.add(selector.name());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceComponentUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceComponentUsageSelectorImpl::new,
                GitLabCiCatalogResourceComponentUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), "x", "x");
    }
}
