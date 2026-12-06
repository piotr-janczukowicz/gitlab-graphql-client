package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutoRemediationConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanProfileConfigurationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"batchUpdates\":true" + "," + "\"__typename\":\"AutoRemediationConfiguration\"" + "}";

    private static List<Object> readWithArguments(final GitLabScanProfileConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabAutoRemediationConfigurationSelector.class,
                GitLabAutoRemediationConfigurationSelector::batchUpdates));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanProfileConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScanProfileConfigurationSelectorImpl::new,
                GitLabScanProfileConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
