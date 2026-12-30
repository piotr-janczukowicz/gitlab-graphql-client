package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryLinkType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoRegistryLinkSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"path\":\"x\"" + "," + "\"text\":\"x\"" + "," + "\"type\":\"VIEW_MODEL\"" + "}";

    private static List<Object> readWithArguments(final GitLabGeoRegistryLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.path());
        values.add(selector.text());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGeoRegistryLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGeoRegistryLinkSelectorImpl::new,
                GitLabGeoRegistryLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", GitLabGeoRegistryLinkType.VIEW_MODEL);
    }
}
