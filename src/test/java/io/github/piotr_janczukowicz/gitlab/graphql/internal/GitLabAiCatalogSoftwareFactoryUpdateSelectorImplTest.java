package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogSoftwareFactoryUpdateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"newerVersionAvailable\":true" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogSoftwareFactoryUpdateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.newerVersionAvailable());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogSoftwareFactoryUpdateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogSoftwareFactoryUpdateSelectorImpl::new,
                GitLabAiCatalogSoftwareFactoryUpdateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
