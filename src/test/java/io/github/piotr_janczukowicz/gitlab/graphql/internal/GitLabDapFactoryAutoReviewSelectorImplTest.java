package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDapFactoryAutoReviewSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"available\":true" + "," + "\"decisionsAvailable\":true" + "," + "\"decisionsEnabled\":true" + ","
                    + "\"decisionsLocked\":true" + "," + "\"enabled\":true" + "," + "\"locked\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDapFactoryAutoReviewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.available());
        values.add(selector.decisionsAvailable());
        values.add(selector.decisionsEnabled());
        values.add(selector.decisionsLocked());
        values.add(selector.enabled());
        values.add(selector.locked());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDapFactoryAutoReviewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDapFactoryAutoReviewSelectorImpl::new,
                GitLabDapFactoryAutoReviewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true);
    }
}
