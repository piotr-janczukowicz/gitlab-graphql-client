package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabFeatureFlagSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"path\":\"x\"" + "," + "\"reference\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabFeatureFlagSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.reference());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabFeatureFlagSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabFeatureFlagSelectorImpl::new, GitLabFeatureFlagSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x", "x");
    }
}
