package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIntelligenceConfigSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dataSourceClickhouse\":true" + "}";

    private static List<Object> readWithArguments(final GitLabIntelligenceConfigSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dataSourceClickhouse());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIntelligenceConfigSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIntelligenceConfigSelectorImpl::new,
                GitLabIntelligenceConfigSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
