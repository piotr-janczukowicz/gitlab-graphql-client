package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMetricImageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"fileName\":\"x\"" + "," + "\"filePath\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + "," + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMetricImageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fileName());
        values.add(selector.filePath());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMetricImageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMetricImageSelectorImpl::new, GitLabMetricImageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x");
    }
}
