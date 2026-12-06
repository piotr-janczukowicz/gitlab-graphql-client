package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogResourceSemverSelectorImplTest {

    private static final String RESPONSE = "{" + "\"major\":1" + "," + "\"minor\":1" + "," + "\"patch\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogResourceSemverSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.major());
        values.add(selector.minor());
        values.add(selector.patch());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceSemverSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceSemverSelectorImpl::new,
                GitLabCiCatalogResourceSemverSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1);
    }
}
