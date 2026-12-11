package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogItemConsumerPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminAiCatalogItemConsumer\":true" + ","
            + "\"executeAiCatalogItem\":true" + "," + "\"readAiCatalogItemConsumer\":true" + ","
            + "\"readAiCatalogItemConsumerVariable\":true" + "," + "\"updateAiCatalogItemConsumerVariable\":true" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogItemConsumerPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminAiCatalogItemConsumer());
        values.add(selector.executeAiCatalogItem());
        values.add(selector.readAiCatalogItemConsumer());
        values.add(selector.readAiCatalogItemConsumerVariable());
        values.add(selector.updateAiCatalogItemConsumerVariable());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogItemConsumerPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogItemConsumerPermissionsSelectorImpl::new,
                GitLabAiCatalogItemConsumerPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true);
    }
}
