package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogItemPermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"adminAiCatalogItem\":true" + "," + "\"forceHardDeleteAiCatalogItem\":true" + ","
                    + "\"readAiCatalogItem\":true" + "," + "\"reportAiCatalogItem\":true" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogItemPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminAiCatalogItem());
        values.add(selector.forceHardDeleteAiCatalogItem());
        values.add(selector.readAiCatalogItem());
        values.add(selector.reportAiCatalogItem());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogItemPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogItemPermissionsSelectorImpl::new,
                GitLabAiCatalogItemPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}
