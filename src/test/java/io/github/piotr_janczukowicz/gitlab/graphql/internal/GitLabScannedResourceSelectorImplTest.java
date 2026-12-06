package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScannedResourceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"requestMethod\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabScannedResourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.requestMethod());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScannedResourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScannedResourceSelectorImpl::new,
                GitLabScannedResourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
