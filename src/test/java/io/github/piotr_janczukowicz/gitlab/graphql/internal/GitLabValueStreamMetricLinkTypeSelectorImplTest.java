package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabValueStreamMetricLinkTypeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"docsLink\":true" + "," + "\"label\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabValueStreamMetricLinkTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.docsLink());
        values.add(selector.label());
        values.add(selector.name());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabValueStreamMetricLinkTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamMetricLinkTypeSelectorImpl::new,
                GitLabValueStreamMetricLinkTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x");
    }
}
